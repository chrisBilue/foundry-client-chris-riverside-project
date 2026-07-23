# Riverside Family Health SDUI contract — v1 (human spec)

Authored by `define-sdui-contract`, corrected once real discovery material
(`project/inputs/*` — client brief, RFP, functional spec, workshop notes, interviews, and the
`RFH Test app design.pdf` design reference) superseded the earlier no-baseline placeholder — see
`CONTEXT.md`. Every fixture under `:app/src/main/assets/sdui/screens/*.json` must validate
against `schema.json`; the engine decodes only these shapes.

**On the `Header` shape change and the shrunk Action taxonomy below**: this correction happened
before anything shipped against the earlier v1 shapes (no external consumer exists yet), so it's
applied in place rather than via a `schemaVersion` bump — every fixture was rewritten in the same
pass. Post-release, a change like this (removing `Header.title`, removing unused Action types)
would require the additive-only discipline (§8) instead.

**How `schema.json` is enforced in this build**: rather than pulling in a generic JSON-Schema
engine (e.g. ajv, as the sibling iOS mould does), `test-android`'s decode/corpus gate
(`FixtureCorpusTest` in `:app`) enforces the contract operationally — every bundled fixture must
decode through the SAME sealed `Component`/`Action` models `schema.json` documents, which already
fails fast on a malformed known type (missing required field) and never silently accepts a shape
`schema.json` wouldn't. `schema.json` itself remains the authoritative machine-readable reference
(and the drop-in target if a generic validator is added later); it documents exactly what the
Kotlin decoder enforces.

## Hierarchy

```
Screen
 ├─ header?: Header
 └─ sections: [Section]
      └─ components: [Component]   (sealed, "type"-discriminated; some types nest more Components)
```

### `Screen`
| Field | Type | Required | Notes |
|---|---|---|---|
| `schemaVersion` | int | yes | `1` for this version. |
| `id` | string | yes | Fixture identity, equal to `route`. |
| `route` | string | yes | Nav route key (`appointments`, `book`, `messages`, `profile`). |
| `title` | string? | no | Not rendered by the engine directly; carried for logging/accessibility. Screen titles are rendered via `header`. |
| `header` | Header? | no | Omit only if the screen truly has no header (none of our screens omit it). |
| `background` | color token (string) | **yes** | The page background. Never assumed — always explicit (§ invariant: a page in the same colour as its cards makes them invisible). |
| `contentPadding` | spacing token (string) or `null` | **yes** (key present; value may be `null`) | Outer screen-edge inset. `null` means zero — used only when every card supplies its own margin (not the case in this contract; all our screens use `spacing.md`). |
| `sections` | [Section] | yes | Top-to-bottom, independent, reorderable. |

### `Header`
| Field | Type | Required |
|---|---|---|
| `components` | [Component] | yes — rendered as a **vertical stack** (e.g. a small greeting `text` above a big `heading`, per the Appointments design — a two-line title block, not a single string + trailing row). |
| `pinned` | bool | **yes** — `true` = sticky (stays while body scrolls), `false` = scrolls with content. A normal (non-sticky) header is still set, never omitted. |

(Earlier version had a dedicated `title: String?` + trailing-row `components`, rendered as a
horizontal `Row`. Corrected because the real design's header is two stacked lines — a greeting
plus a heading — not a title with a trailing icon action; no fixture used the trailing-action
shape in practice.)

### `Section`
| Field | Type | Required |
|---|---|---|
| `id` | string | yes |
| `spacing` | spacing token? | no (default: no extra gap beyond each child's own spacing) — the gap between this section's top-level components. |
| `components` | [Component] | yes |

## Component catalogue (closed — 14 types + fallback)

See `catalogue.md` for the full field-by-field spec. Discriminator field: `type`.

`text, heading, icon, avatar, badge, spacer, divider, verticalStack, horizontalStack, card,
button, tabGroup, chipFilter, emptyState`

Any `type` string outside this list is **unknown** → the engine skips that node and renders
its siblings (§6). It never renders an error in the node's place.

`chipFilter` is new in this correction — the real design's clinic filter (a horizontally
scrollable pill row: "All clinics" / "Central" / "North" / "East"), structurally like `tabGroup`
(fixture carries every option's full content; selection is local UI state) but a visually and
interactionally distinct primitive (pills, not an underlined tab strip).

## Action taxonomy (§7 — typed data, never code)

Discriminator field: `type`.

| Type | Params | Fired by |
|---|---|---|
| `navigate` | `route: string` | The empty-state "Book an appointment" button |
| `refresh` | *(none)* | Pull-to-refresh |
| `noop` | *(none)* | Placeholder / disabled affordances |

**Removed in this correction**: `reschedule`, `cancelAppointment`, `joinCall`. All three were
speculative — invented before any design or functional detail existed. `joinCall` directly
contradicted the RFP (telehealth is explicitly out of scope for this release); `reschedule`/
`cancelAppointment` correspond to real, in-scope future functionality (RFP §4.3) but nothing is
designed for them yet (functional spec §9), and no current fixture fires them. They will be
added back additively — new `Action` subtypes, same closed-catalogue discipline — once that work
is actually scoped.

## Tokens (never raw literals in a fixture or renderer — see `:design-system`)

- **Colour**: `color.primary, color.primaryMuted, color.onPrimary, color.surface,
  color.surfaceMuted, color.textPrimary, color.textSecondary, color.divider, color.success,
  color.successBg, color.warning, color.warningBg, color.neutral, color.neutralBg,
  color.danger, color.dangerBg`.
- **Typography**: `type.headingLg, type.headingSm, type.bodyMd, type.bodySm, type.labelSm`.
- **Spacing**: `spacing.xs(4dp), spacing.sm(8dp), spacing.md(16dp), spacing.lg(24dp),
  spacing.xl(32dp)`.
- **Radius**: `radius.sm(8dp), radius.md(12dp), radius.lg(20dp)`.
- **Elevation**: `elevation.none, elevation.sm, elevation.md`.
- **Icon size**: `icon.sm(16dp), icon.md(24dp), icon.lg(48dp)`.
- **Avatar size**: `avatar.sm(32dp), avatar.md(40dp), avatar.lg(56dp)`.

A token name unknown to `:design-system`'s token maps falls back to a neutral default
(never a crash) — see `generate-design-system`.

## Versioning (§8 — additive only)

`schemaVersion: 1` today. Future changes may only **add** optional fields or **add** new
`type`/`tone`/`style` enum members with their own renderer branch — never remove, rename, or
retype an existing field, and never make a previously-optional field required. A breaking
change requires a `schemaVersion` bump + a migration note here.

## Forward-compat (§6)

- Unknown `Component.type` → skip the node, render siblings.
- Unknown `Action.type` → the dispatcher's fallback handler no-ops (logs, does not crash).
- Unknown enum value inside a known type (e.g. a future `badge.tone`) → falls back to
  `neutral` styling rather than crashing (`@SafeEnum`-equivalent via a `kotlinx.serialization`
  contextual fallback — see `generate-core-engine`).
