# Riverside Clinic (iOS SDUI) — architecture

Built against the Bilue Foundry `foundry-mould-ios-sdui` blueprint (`blueprints/architecture.md`),
adapted for a from-scratch build with no pre-existing native iOS app to port from (same situation
as the Android build — see `../../.claude/ios-port/CONTEXT.md` for the adaptation notice). Only
the **Appointments** tab has real content this task; Book/Messages/Profile are stub tabs so the
4-tab shell described in `requirements.md` is fully real and navigable. The mould's own
`build-screen`/`add-component` skills assume a scaffold already exists (they compose an existing
component library into a fixture); this repo's `Packages/`/`App/`/`fixtures/`/`docs/` scaffold is
what had to be bootstrapped first, following the mould's architecture blueprint directly since no
`scaffold-ios-project` skill is wired in this workspace.

## Package graph

```
App/RiversideSDUI
 ├─ SDUIEngine        (leaf: Foundation-only, Codable Screen/Component/Action)
 ├─ ScreenTransport   (Foundation; depends on SDUIEngine)
 ├─ DesignSystem      (SwiftUI; leaf besides SwiftUI itself)
 └─ SDUIComponents    (SwiftUI; depends on SDUIEngine, DesignSystem)
```

Dependency direction is strictly downward. No feature modules — a "feature" is a JSON fixture +
tab route, not a Swift package.

| Package | Responsibility |
|---|---|
| `SDUIEngine` | `Component`/`Action` enums (one case per catalogue type, `.unknown` fallback) + `Screen`/`Section`/`Header`. Custom `Decodable` per type — decode-total for optional fields, throws (fails fast) on a genuinely missing required field or a violated cross-field rule (avatar/emptyState), matching the Android decoder's behaviour for this contract field-for-field (see `docs/SCHEMA.md`'s note on the deliberate V6 deviation). |
| `ScreenTransport` | `ScreenService` protocol; `ScreenAssetReader` (a plain async closure, no platform coupling); `MockScreenService` (reads `sdui/screens/<route>.json` via the reader, bound by default in the app target); `RemoteScreenService` (`URLSession`-backed, unbound — no server yet). |
| `DesignSystem` | SwiftUI tokens: colour (light/dark, ported hex-for-hex from Android's `RiversideColors.kt`), typography, spacing, corner radius, elevation, icon/avatar size, `RiversideAssets` (logical name → SF Symbol). `RiversideTheme` installs the token set into the environment and follows system dark mode. |
| `SDUIComponents` | `ComponentView` — one `switch` branch per catalogue type (a compiler-exhaustive `switch` over the `Component` enum, so the renderer set is closed and complete **by construction** — a missing arm is a build error), a neutral fallback for `.unknown`, and the top-level `SduiScreen` view. |
| `App/RiversideSDUI` | `RiversideSDUIApp` (`@main`), `RiversideApp` (`TabView` shell + the shell-level Action dispatcher), `SduiTabScreen` (generic route→render glue, one `SduiScreenViewModel` per tab), `MockScreenService` wiring. |

## SDUI data flow

```
ScreenService.screen(route)          — MockScreenService reads sdui/screens/<route>.json
        ▼                              from the app bundle (fixtures/sdui/screens/, folder-referenced)
JSONDecoder().decode(Screen.self)    — malformed known field → DecodingError →
        ▼                              caught by SduiScreenViewModel → .error state (fail fast)
Screen → Section → Component tree    — sections independent & reorderable
        ▼
ComponentView (exhaustive switch)     — enum case → its one renderer; `.unknown` → renders
        ▼                              nothing, siblings render normally
SwiftUI renderers                     — consume DesignSystem tokens only, never literals
        ▼
Action dispatch                       — typed Action → SduiTabScreen (intercepts .refresh) →
                                         RiversideApp's shell dispatcher (.navigate → tab switch)
```

## Dumb-renderer invariant (shared SDUI invariant #1)

No renderer, view model, or dispatcher branches on eligibility, feature flags, locale, or any
other product decision. Whether an appointment shows a "Join video call" affordance or not is
data the fixture author decided (in this build's case: never — telehealth is out of scope,
RFP §3), not something the client computes.

## Contract

`docs/SCHEMA.md` (human spec, cross-referencing Android's `schema.md`), `docs/sdui.schema.json`
(machine schema, copied verbatim from the Android build — same contract, both platforms),
`docs/CATALOGUE.md` (14 component types + fallback, copied verbatim), `port/contract/assets-map.json`
(logical asset name → this build's SF Symbol mapping is in `DesignSystem.RiversideAssets`, not a
per-platform resource file, since no vector art exists to convert on either platform).

## Environment note

Generated on a machine with the Xcode **Command Line Tools** only — no full Xcode.app, so no
`xcodebuild`/simulator (`xcodegen` itself was installed via Homebrew, since it only generates a
project file and doesn't need Xcode to run). What was verified: `swift build`/`swift test` for
all 4 Swift packages compiles and passes on the host macOS toolchain (Swift 6.1.2) —
`SDUIEngine` (12 tests) and `ScreenTransport` (2 tests) both green; `SDUIComponents`/
`DesignSystem` (SwiftUI) compile cleanly too (`swift build`, no test target — matches the
Android build's own gap: Compose/SwiftUI render-layer tests need a simulator/device, not written
here either). `xcodegen generate` ran successfully — `RiversideSDUI.xcodeproj` exists on disk
with both targets/schemes wired. `xcodebuild test` (the App-target `FixtureCorpusTests` + the
full hard gate) has **not** been run — `xcodebuild` itself requires full Xcode.app, not
installed here; see `port/ledger.json` and the final report for the exact command once it is.
