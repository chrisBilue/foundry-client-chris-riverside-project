# Component catalogue — v1 (closed: 14 types + neutral fallback)

Every entry: required fields, optional fields (with default), and which tokens it consumes.
`generate-common-components` must produce **exactly one renderer per type, plus the
fallback** — no more, no fewer.

## `text`
- `value: String` (required)
- `style: String = "type.bodyMd"` (typography token)
- `color: String = "color.textPrimary"` (colour token)
- `maxLines: Int? = null` (null = unlimited)

## `heading`
- `value: String` (required)
- `style: String = "type.headingSm"` (typography token — screens use `type.headingLg` for the
  page title, `type.headingSm` for a card's doctor-name row)
- `color: String = "color.textPrimary"`

## `icon`
- `asset: String` (required — logical name resolved via `assets-map.json`)
- `tint: String? = "color.textSecondary"` (colour token; `null` = render the vector's own
  colours untinted — used nowhere in this fixture set today, reserved for future full-colour
  icons)
- `size: String = "icon.md"` (icon-size token)
- Purely decorative — no `action` field. (An earlier version added one for a header "+" button
  that the real design doesn't have; removed rather than left as unused surface area. If a
  future screen genuinely needs a tappable icon, re-add it additively then.)

## `avatar`
- `initials: String?` — required unless `imageAsset` is set
- `imageAsset: String?` — logical name; if present, takes priority over `initials`
- `background: String = "color.primaryMuted"` (colour token — the tint circle behind initials)
- `size: String = "avatar.md"` (avatar-size token)
- **Validation**: at least one of `initials`/`imageAsset` must be non-null; a fixture with
  neither is a contract bug (fails fast at the parse boundary, §3/§6 — this is a malformed
  required-field case, not an unknown type).

## `badge`
- `label: String` (required)
- `tone: String = "neutral"` — one of `success | warning | neutral | danger`. An unrecognised
  tone string falls back to `neutral` (never crashes) — see `generate-core-engine`'s
  `@SafeEnum`-equivalent handling.
- Tone → token pair (background/text), fixed by `:design-system`:
  - `success` → `color.successBg` / `color.success`
  - `warning` → `color.warningBg` / `color.warning`
  - `neutral` → `color.neutralBg` / `color.neutral`
  - `danger` → `color.dangerBg` / `color.danger`

## `spacer`
- `size: String = "spacing.md"` (spacing token — the spacer's fixed dimension along its
  parent's main axis)

## `divider`
- `color: String = "color.divider"`
- `thickness: String = "1dp"` *(not a token — a hairline is a fixed 1dp everywhere; the ONE
  literal permitted in this catalogue, by design, same as Android's own `Divider` default)*

## `verticalStack`
- `children: [Component]` (required, ordered)
- `spacing: String? = null` (gap between children)
- `alignment: String = "start"` — one of `start | center | end | stretch` (cross-axis, i.e.
  horizontal, alignment of children)

## `horizontalStack`
- `children: [Component]` (required, ordered)
- `spacing: String? = null`
- `alignment: String = "start"` — one of `start | center | end | spaceBetween`. `spaceBetween`
  requires the stack to fill its available width (the renderer sets `fillMaxWidth()` whenever
  `alignment == "spaceBetween"`, per the "collapsed space-between" defect class — never
  wrap-content in that case).

## `card`
- `children: [Component]` (required, ordered, rendered as a vertical stack inside the card)
- `padding: String = "spacing.md"`
- `background: String = "color.surface"`
- `corner: String = "radius.md"`
- `elevation: String = "elevation.sm"`
- `action: Action? = null` — if present, the whole card is one tap target (Modifier.clickable);
  if null, the card is inert and any interactivity lives in its `button` children.

## `button`
- `label: String` (required)
- `style: String = "primary"` — one of `primary | secondary | destructive`, each its own fixed
  colour/border treatment from `:design-system` (never an `else` falling through to
  `primary` — every variant gets its own branch per the "unbranched style variants" defect
  class). An unrecognised style falls back to `secondary` (visually neutral, never silently
  becomes the loud primary/destructive treatment).
- `action: Action` (required)
- `enabled: Boolean = true`

## `tabGroup`
- `tabs: [{ title: String, content: [Component] }]` (required, ≥ 1)
- `selectedIndex: Int = 0`
- `sticky: Boolean = false` — `true` pins the tab strip while only the selected tab's content
  scrolls; **not used in this contract's fixtures** (all tab strips scroll with the page), but
  declared now since the field is cheap and avoids a future non-additive change.
- Switching tabs is **local UI state** in the renderer (`remember { mutableStateOf(...) }`
  seeded from `selectedIndex`) — never a dispatched `Action`.

## `chipFilter`
- `groups: [{ label: String, content: [Component] }]` (required, ≥ 1) — each group owns its own
  full content list, exactly like `tabGroup`'s `tabs`.
- `selectedIndex: Int = 0`
- Renders as a **horizontally-scrollable row of pill chips** (Material3 `FilterChip`), not an
  underlined tab strip — the visual/interaction distinction from `tabGroup` that justifies a
  separate type (e.g. Appointments' clinic filter: "All clinics" / "Central" / "North" / "East").
- Selecting a chip is **local UI state**, identical in kind to `tabGroup`'s tab selection — never
  a dispatched `Action`, never a re-fetch. A group with nothing to show authors an `emptyState`
  as that group's `content` (a list of exactly one component) rather than an empty list — same
  convention as `tabGroup`.

## `emptyState`
- `icon: String` (required — logical asset name)
- `heading: String` (required)
- `text: String? = null`
- `buttonLabel: String? = null`
- `buttonAction: Action? = null`
- **Validation**: `buttonLabel` and `buttonAction` are both-or-neither — a fixture with one but
  not the other is a contract bug (fails fast).

## Neutral fallback (unknown `type`)
Renders **nothing** (a zero-size composable) and logs the unknown type once — never a visible
placeholder box, never an error screen (§5). Siblings render normally (§6).
