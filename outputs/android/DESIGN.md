# Riverside Family Health — design system (`:design-system`)

A calm, high-legibility palette matched to `project/inputs/RFH Test app design.pdf` (a deep
forest/pine green accent, off-white page background, white cards) — corrected from a teal-blue
guess made before any design reference existed. Token names are exactly what fixtures reference
by string — see `port/contract/schema.md`'s token catalogue. Renderers in `:sdui-components`
resolve a token name via `RiversideTokens` and MUST NOT contain raw hex/dp literals (the one
declared exception is `divider`'s 1dp hairline, called out explicitly in `catalogue.md`).

## Colour (light)

| Token | Value | Use |
|---|---|---|
| `color.primary` | `#1E6B4B` (deep forest green) | Selected clinic-filter chip, selected bottom-nav tab |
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

Dark variants are defined in the same token map (see `RiversideColors`) using the standard
Material3 dark-surface convention (raised surfaces lighter than the base, text inverted); the
app follows system dark mode.

## Typography

| Token | Size / weight |
|---|---|
| `type.headingLg` | 22sp / SemiBold — screen title |
| `type.headingSm` | 16sp / SemiBold — card title (e.g. doctor name) |
| `type.bodyMd` | 15sp / Regular — primary body text |
| `type.bodySm` | 13sp / Regular — secondary/meta text |
| `type.labelSm` | 10sp / Medium — bottom-nav labels (deliberately small + `maxLines=1` so a
  longer tab title never wraps and clips inside the bar's fixed height) |

Font family: the Android system default (`FontFamily.Default`) — no custom brand font exists
for this build.

## Spacing / radius / elevation

| Token | Value |
|---|---|
| `spacing.xs` | 4dp |
| `spacing.sm` | 8dp |
| `spacing.md` | 16dp |
| `spacing.lg` | 24dp |
| `spacing.xl` | 32dp |
| `radius.sm` | 8dp |
| `radius.md` | 12dp |
| `radius.lg` | 20dp |
| `elevation.none` | 0dp |
| `elevation.sm` | 1dp |
| `elevation.md` | 3dp |
| `icon.sm` / `icon.md` / `icon.lg` | 16dp / 24dp / 48dp |
| `avatar.sm` / `avatar.md` / `avatar.lg` | 32dp / 40dp / 56dp |

## Unknown-token fallback

A token name a renderer doesn't recognise resolves to a safe neutral default (e.g. an unknown
colour token → `color.textPrimary`; an unknown spacing token → `spacing.md`) — never a crash,
matching the engine's unknown-*type* fallback philosophy at the token level too.
