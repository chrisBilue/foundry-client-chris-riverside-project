# Riverside Clinic (Android SDUI) — architecture

Built by the Bilue Foundry android-sdui mould, adapted for a from-scratch build with no iOS
baseline (see `../../.claude/android-port/CONTEXT.md` for the adaptation notice). Only the
**Appointments** tab has real content this task; Book/Messages/Profile are stub tabs so the
4-tab shell described in `requirements.md` is fully real and navigable.

## Module graph

```
:app
 ├─ :sdui-schema        (leaf: pure Kotlin, kotlinx.serialization only)
 ├─ :sdui-transport     (Kotlin + Ktor; depends on :sdui-schema)
 ├─ :sdui-engine        (Android lib; depends on :sdui-schema, :sdui-transport)
 ├─ :sdui-components    (Android lib, Compose; depends on :sdui-engine, :design-system)
 └─ :design-system      (Android lib, Compose; leaf besides :sdui-schema)
```

Dependency direction is strictly downward (`implementation`). No feature modules — a
"feature" is a JSON fixture + route, not a code module.

| Module | Responsibility |
|---|---|
| `:sdui-schema` | `@Serializable` sealed `Component`/`Action` hierarchy + `Screen`/`Section`/`Header`. The shared `Json` instance lives here (`ignoreUnknownKeys=true`, `explicitNulls=false`, `isLenient=false`). Unknown `type` decodes to a sealed `Unknown` member (never a crash) via a `JsonContentPolymorphicSerializer`. |
| `:sdui-transport` | `ScreenService` interface; `ScreenAssetReader` (Android-free asset abstraction); `MockScreenService` (reads `assets/sdui/screens/<route>.json` via the reader, bound by default); `KtorScreenService` (Ktor/OkHttp, unbound — no server yet). |
| `:sdui-engine` | `SduiScreenViewModel` (route → `UiState`), `ActionDispatcher` (named handler registry). No UI. |
| `:design-system` | Compose tokens: colour (light/dark), typography, spacing, corner radius, elevation. `RiversideTheme` wraps `MaterialTheme`. |
| `:sdui-components` | `ComponentView` — one Compose branch per catalogue type (compiler-exhaustive `when` over the sealed `Component`, so the renderer set is closed and complete **by construction**), a neutral fallback for `Unknown`, and the top-level `SduiScreen` composable. |
| `:app` | Hilt `Application`, `MainActivity` (Compose host + `NavHost`), DI graph (binds `ScreenService → MockScreenService`, `ScreenAssetReader → AndroidAssetReader`), the 4-tab `NavigationBar` scaffold. |

## SDUI data flow

```
ScreenService.screen(route)          — MockScreenService reads assets/sdui/screens/<route>.json
        ▼
shared Json.decodeFromString<Screen> — malformed known field → SerializationException →
        ▼                              caught by the ViewModel → UiState.Error (fail fast, §3/§6)
Screen → Section → Component tree    — sections independent & reorderable (§4)
        ▼
ComponentView (exhaustive `when`)     — sealed type → its one renderer; `Unknown` → renders
        ▼                              nothing, logs once, siblings render normally (§5/§6)
Compose renderers                     — consume :design-system tokens only, never literals
        ▼
Action dispatch                       — typed Action → ActionDispatcher → named handler (§7)
```

## Dumb-renderer invariant (§1)

No renderer, ViewModel, or dispatcher branches on eligibility, feature flags, locale, or any
other product decision. The Appointments fixture's "Join video call" button existing or not
per appointment is **data the fixture author decided**, not something the client computes.

## Contract

`port/contract/schema.md` (human spec), `schema.json` (machine schema — validated by
`AppointmentsFixtureValidationTest`), `catalogue.md` (13 component types + fallback),
`assets-map.json` (logical asset name → drawable resource → tint).

## Environment note

Generated on a machine with no Java/Android SDK. A local JDK 17 was installed (Homebrew) to
verify what's possible without the Android SDK: `./gradlew --configure-on-demand
:sdui-schema:test :sdui-transport:test` — **BUILD SUCCESSFUL, 12/12 unit tests pass** (the
wire-contract decode/serialization logic, including the unknown-type/action fallback paths,
is real and verified). The 4 Android/Compose modules still need a real Android SDK
(`compileSdk 34`) to compile; that was not installed here per explicit choice. `./gradlew
assembleDebug` — the full hard gate — has **not** been run. See the final report /
`port/ledger.json` for exact next steps.
