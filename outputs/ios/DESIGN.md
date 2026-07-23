# Riverside Family Health — design system (`Packages/DesignSystem`)

Identical palette to the Android build's `DESIGN.md` — a calm, high-legibility deep forest/pine
green accent, off-white page background, white cards, matched to `project/inputs/RFH Test app
design.pdf`. Every hex value below is copied unchanged from Android's `RiversideColors.kt` so both
platforms render the same fixture with the same colours. Token names are exactly what fixtures
reference by string — see `docs/SCHEMA.md`'s token catalogue. Renderers in `SDUIComponents`
resolve a token name via `RiversideTokens` and MUST NOT contain raw hex/point literals (the one
declared exception is `divider`'s 1pt hairline, called out in `docs/CATALOGUE.md`).

## Colour (light)

| Token | Value | Use |
|---|---|---|
| `color.primary` | `#1E6B4B` (deep forest green) | Selected clinic-filter chip, selected tab bar item |
| `color.primaryMuted` | `#DCEFE3` | Avatar tint background |
| `color.onPrimary` | `#FFFFFF` | Text/icons on `color.primary` |
| `color.surface` | `#FFFFFF` | Card background |
| `color.surfaceMuted` | `#F2F5F5` | Page background |
| `color.textPrimary` | `#16232A` | Primary text |
| `color.textSecondary` | `#5B6B70` | Secondary text, chrome icons |
| `color.divider` | `#E1E7E8` | Hairline dividers |
| `color.success` / `color.successBg` | `#1E8E5A` / `#E3F5EC` | `badge` tone: confirmed/upcoming-good |
| `color.warning` / `color.warningBg` | `#B26A00` / `#FCEFDD` | `badge` tone: pending |
| `color.neutral` / `color.neutralBg` | `#5B6B70` / `#ECEFF0` | `badge` tone: completed |
| `color.danger` / `color.dangerBg` | `#B3261E` / `#FBE9E7` | `badge` tone: cancelled; `button` destructive |

Dark variants are defined alongside (`darkRiversideColors` in `RiversideColors.swift`), same hex
values as Android's `DarkRiversideColors`; the app follows system dark mode via
`@Environment(\.colorScheme)`.

## Typography

| Token | Size / weight |
|---|---|
| `type.headingLg` | 22pt / Semibold — screen title |
| `type.headingSm` | 16pt / Semibold — card title (e.g. doctor name) |
| `type.bodyMd` | 15pt / Regular — primary body text |
| `type.bodySm` | 13pt / Regular — secondary/meta text |
| `type.labelSm` | 10pt / Medium — tab bar labels |

Font family: the system default (`Font.system`) — no custom brand font exists for this build, on
either platform.

## Spacing / radius / elevation

| Token | Value |
|---|---|
| `spacing.xs` | 4pt |
| `spacing.sm` | 8pt |
| `spacing.md` | 16pt |
| `spacing.lg` | 24pt |
| `spacing.xl` | 32pt |
| `radius.sm` | 8pt |
| `radius.md` | 12pt |
| `radius.lg` | 20pt |
| `elevation.none` | 0 |
| `elevation.sm` | 1 (mapped to a subtle `.shadow(radius:)`, since iOS has no direct Material-elevation equivalent) |
| `elevation.md` | 3 |
| `icon.sm` / `icon.md` / `icon.lg` | 16pt / 24pt / 48pt |
| `avatar.sm` / `avatar.md` / `avatar.lg` | 32pt / 40pt / 56pt |

## Icons

No design-team icon set was supplied for either platform. Android hand-authored vector
drawables; iOS uses the platform-idiomatic equivalent — system **SF Symbols** — via
`RiversideAssets.symbolName(for:)`, keyed by the SAME logical names in
`port/contract/assets-map.json` (`icon-calendar` → `calendar`, `icon-tab-book` →
`calendar.badge.plus`, etc.). An unrecognised logical name falls back to a neutral placeholder
glyph (`questionmark.circle`), never a crash.

## Unknown-token fallback

A token name a renderer doesn't recognise resolves to a safe neutral default (e.g. an unknown
colour token → `color.textPrimary`; an unknown spacing token → `spacing.md`) — never a crash,
matching the engine's unknown-*type* fallback philosophy at the token level too, and matching
Android's `RiversideTokens` fallback behaviour exactly.
