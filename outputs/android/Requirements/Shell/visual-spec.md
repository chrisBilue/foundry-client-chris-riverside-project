# App shell — visual spec (self-authored; no iOS baseline)

## Tab bar
Material3 `NavigationBar`, 4 items, **real order** (from `requirements.md`, verbatim — the
only source of truth available):

| # | Tab | Route | Icon | Content this task |
|---|---|---|---|---|
| 1 | Appointments | `appointments` | `icon-tab-appointments` (calendar) | **Full build** |
| 2 | Book | `book` | `icon-tab-book` (plus-in-calendar) | Stub placeholder |
| 3 | Messages | `messages` | `icon-tab-messages` (chat bubble) | Stub placeholder |
| 4 | Profile | `profile` | `icon-tab-profile` (person) | Stub placeholder |

Selected item: icon + label tinted `color.primary`, label weight `medium`. Unselected: icon +
label tinted `color.textSecondary`. Label typography: `type.labelSm` (10sp), `maxLines = 1`,
`TextOverflow.Ellipsis` (guards long labels from wrapping/clipping in the fixed-height bar).

## Stub tab screens (Book / Messages / Profile)
Each is a minimal, honest placeholder — NOT a fake feature: a centred `emptyState` with an
icon, a heading naming the tab, and body text `"<Tab> is coming soon."`. No button (nothing to
navigate to). This keeps the 4-tab shell real and navigable per requirements.md without
pretending unbuilt features exist.
