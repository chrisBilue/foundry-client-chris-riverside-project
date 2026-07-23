# Riverside Family Health SDUI contract — v1 (iOS)

This is the **same cross-platform contract** as `project/outputs/android/port/contract/schema.md`
— same `schemaVersion: 1`, same 14-type + fallback component catalogue, same 3-member Action
taxonomy, same tokens. `docs/sdui.schema.json` (copied verbatim from the Android build's
`port/contract/schema.json`) is the single machine-readable source of truth for **both**
platforms; `fixtures/screens/*.json` are the SAME fixture files the Android build bundles as
`app/src/main/assets/sdui/screens/*.json` — copied here unchanged, not re-authored. This is the
whole point of Server-Driven UI: one server payload renders correctly on both clients.

Full narrative (why the shapes are what they are — the header correction, the dropped
telehealth/reschedule/cancel actions, the clinic-filter chip design) lives in the Android build's
`schema.md`; this file only documents where the iOS **decoder** deliberately makes a different,
justified choice than the generic iOS mould template's decode posture.

## How `docs/sdui.schema.json` is enforced in this build

Same operational posture as Android: rather than pulling in a JSON-Schema validator (ajv) at
build time, `Packages/SDUIEngine`'s own `Codable` models enforce the contract directly — every
fixture must decode through the SAME `Screen`/`Component`/`Action` types this file documents.
`docs/sdui.schema.json` remains the authoritative machine-readable reference (and the drop-in
target for `ajv-cli` if a generic validator is added later, per the iOS mould blueprint's build
gates); it documents exactly what `SDUIEngine`'s decoder enforces. The `App/RiversideSDUITests`
`FixtureCorpusTests` suite is the decode/corpus gate, mirroring Android's `FixtureCorpusTest`.

## Deliberate deviation from the generic mould's V6 ("decode is total, no required fields")

The iOS mould's `rules/invariants.md` V6 says every component spec must decode from `{}` — a
digest written for a different, more permissive schema than this engagement's actual contract.
This engagement's real contract (`catalogue.md`, mirrored from the Android build, which
implements the SAME shared invariant #6 in `CONTEXT.md`: **"malformed known field fails fast;
unknown type skips node"**) has genuinely required fields — `text.value`, `card.children`,
`avatar`'s at-least-one-of `initials`/`imageAsset`, `emptyState`'s both-or-neither
`buttonLabel`/`buttonAction`, etc. `SDUIEngine`'s per-type `Decodable` initializers throw
(`DecodingError`) on a missing required field or a violated cross-field validation rule — the
SAME decode behaviour as the Android build's Kotlin decoder for this same contract, field for
field. This is a scoped, deliberate correction (same pattern as the Android build's own
discovery-driven corrections), not an oversight: true cross-platform SDUI parity means the SAME
malformed payload must fail the SAME way on both clients, which matters more here than following
a generic digest written before this contract existed. What both platforms DO agree with V6/§6
on: an **unrecognised `type`** (never a malformed **known** type) always decodes to `.unknown`/
`Component.Unknown` rather than throwing.

## Component catalogue (closed — 14 types + fallback)

See `docs/CATALOGUE.md` (copied verbatim from Android's `catalogue.md` — same field names,
types, and defaults) for the full field-by-field spec. Discriminator field: `type`.

`text, heading, icon, avatar, badge, spacer, divider, verticalStack, horizontalStack, card,
button, tabGroup, chipFilter, emptyState`

## Action taxonomy (shared invariant #7 — typed data, never code)

| Type | Params | Fired by |
|---|---|---|
| `navigate` | `route: string` | The empty-state "Book an appointment" button — on iOS, `route` selects a `TabView` tab (this app has no navigation stack deeper than its 4 tabs). |
| `refresh` | *(none)* | Pull-to-refresh (intercepted per-tab by `SduiTabScreen`, never reaches the shell dispatcher). |
| `noop` | *(none)* | Placeholder / disabled affordances. |

`reschedule`/`cancelAppointment`/`joinCall` do not exist in this contract (see Android's
`schema.md` for why) — `SDUIEngine.Action`'s `.unknown(type:)` case is what any of those three
(or any future unrecognised action type) decodes to; the app shell treats it as a safe no-op.

## Assets

`port/contract/assets-map.json` (copied verbatim from Android) is the logical-name→asset
mapping. iOS resolves each logical name to a system **SF Symbol** instead of a custom vector
drawable (`DesignSystem.RiversideAssets`) — no design-team icon set was supplied for either
platform, so each platform picked its own idiomatic "simple icon that matches the description"
rather than porting art that doesn't exist.

## Tokens

Identical values to Android's `DESIGN.md`, ported to Swift in `Packages/DesignSystem` — same hex
colours (light + dark), same spacing/radius/elevation/icon/avatar scale, same type-size ramp
(mapped to `Font.system(size:weight:)` since no custom brand font exists for this engagement on
either platform).

## Versioning (shared invariant #8 — additive only)

`schemaVersion: 1` today, same as Android. Future changes may only **add** — never remove,
rename, or retype an existing field, and never promote optional→required. A breaking change
requires a `schemaVersion` bump + a migration note added to **both** platforms' schema docs
(this file and Android's `schema.md`) in the same change.
