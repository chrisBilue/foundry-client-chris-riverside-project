# Appointments — visual spec (from the real design reference)

## Source
`project/inputs/RFH Test app design.pdf` — "RFH Booking · Prototype — Upcoming appointments."
One full-length image, Android + iOS side by side (same design, platform chrome differs only in
status bar / notch treatment — irrelevant to the SDUI payload). Per
`RFH Booking App - Functional Spec - Appointment Booking.md` §9: "the appointments list,
appointment detail and empty state share the same walkthrough" — only the **list** screen image
was supplied; detail and empty state have no visual reference yet (see behaviour.md for how that
gap is handled).

**This supersedes the earlier self-authored spec** (no baseline existed when this app was first
scaffolded). Corrections the real design made to the earlier assumption, explicitly:
- **No Upcoming/Past tabs.** The real screen has a **clinic filter** ("All clinics" / "Central" /
  "North") — a horizontally-scrollable pill/chip row, not a segmented tab strip.
- **No header trailing action button.** There's no "+"/add icon in the header — booking happens
  via the dedicated **Book** tab only (confirmed by the functional spec's design-reference note
  and the bottom nav itself).
- **No avatar, no dividers, no reschedule/cancel/join-call buttons on this screen.** The list card
  is informational only (date, time, status, appointment type, practitioner, clinic) — see
  behaviour.md for why those actions are deliberately NOT built here yet.

## Header
Present. **Not pinned** (scrolls with the content — nothing in the image suggests a fixed app
bar; keep it simple, per Grace Thompson's "not too many steps" feedback). Two stacked lines,
top to bottom:
1. `"Hi, Sarah Whitmore"` — small, secondary-coloured greeting (`type.bodySm`,
   `color.textSecondary`). Sarah Whitmore is the exact name shown in the mock — patient identity/
   login is an unresolved dependency (functional spec §"Not yet resolved"), so this is a literal
   transcription of the mock, not an invented identity.
2. `"Upcoming appointments"` — large bold heading (`type.headingLg`, `color.textPrimary`). This
   is the literal screen title in the design — NOT "Appointments."

## Screen spacing
- `contentPadding`: `spacing.md` (16dp) screen-edge inset, consistent with the card and chip
  layout margins visible in the image.
- Between-block spacing: `spacing.md` between the header block, the clinic filter, and the card
  list; `spacing.sm` between cards.
- Root background: `color.surfaceMuted` (a light off-white/grey) — cards are a bright white
  surface, giving the contrast visible in the reference.

## Clinic filter (new primitive — see "New-type candidates")
A single row of rounded pill chips, horizontally scrollable, single-select:
- `"All clinics"` — selected by default (filled, dark accent background, white text).
- `"Central"` — unselected (outline/light, dark text).
- `"North"` — unselected (outline/light, dark text).

RFH operates **three** clinics (Client Brief §2; RFP §4.4; functional spec FR6: "choose from
RFH's three clinics (Central, North, East)") — the image's chip row shows only two named clinics
alongside "All clinics"; this reads as the visible portion of a scrollable row for this
particular mock patient (whose 3 sample appointments happen to be Central/Central/North), not
evidence that East doesn't exist as a filter option. A 4th `"East"` chip is included for
completeness against the written 3-clinic requirement — its group is empty for this fixture
(exercises the empty-state path deliberately, see behaviour.md).

Selecting a chip is **local UI state** (identical in kind to `tabGroup`'s local tab-selection
exception) — the fixture carries every clinic group's full card list; switching the selected chip
never triggers a new fetch or any client-side eligibility logic.

## Layout tree (ordered, root = scrollable vertical stack)

```
Screen (route: "appointments", background: color.surfaceMuted, contentPadding: spacing.md)
├─ header (NOT pinned)
│  ├─ text "Hi, Sarah Whitmore" (type.bodySm, color.textSecondary)
│  └─ heading "Upcoming appointments" (type.headingLg, color.textPrimary)
└─ section "appointments-filter" (spacing: spacing.md)
   └─ chipFilter (selectedIndex: 0)
      ├─ group "All clinics" → 3 cards (Central, North, Central — see below, in date order)
      ├─ group "Central" → 2 cards (Standard consult, Vaccination)
      ├─ group "North" → 1 card (Care plan review)
      └─ group "East" → 0 cards → emptyState
```

Each **card**, top → bottom / left → right (a `horizontalStack`):
```
card (background: color.surface, corner: radius.md, elevation: elevation.sm)
└─ horizontalStack (alignment: start, spacing: spacing.md)
   ├─ verticalStack "date badge" (alignment: start, spacing: spacing.xs)
   │  ├─ text month, e.g. "JUL" (type.labelSm, color.textSecondary, uppercase in the copy itself)
   │  └─ heading day number, e.g. "23" (type.headingSm, color.textPrimary)
   └─ verticalStack "details" (alignment: start, spacing: spacing.xs)
      ├─ horizontalStack (alignment: spaceBetween)
      │  ├─ text time, e.g. "9:20 AM" (type.bodySm, color.textPrimary)
      │  └─ badge "Confirmed" (tone: success)
      ├─ heading appointment type, e.g. "Standard consult" (type.headingSm, color.textPrimary)
      └─ text "Dr. Amrita Nair · Riverside Central" (type.bodySm, color.textSecondary)
```
No divider, no avatar, no action row, no tap action on the card (see behaviour.md).

## The three sample appointments (transcribed exactly from the image — do not invent others)

| Date | Time | Type | Practitioner | Clinic | Status |
|---|---|---|---|---|---|
| Jul 23 | 9:20 AM | Standard consult | Dr. Amrita Nair | Riverside Central | Confirmed |
| Aug 4 | 2:40 PM | Care plan review | Dr. Michael Chen | Riverside North | Confirmed |
| Aug 14 | 11:00 AM | Vaccination | Dr. Amrita Nair | Riverside Central | Confirmed |

## Assets
No new assets — the date-badge, time and status rows are pure text/heading/badge composition, no
icons or avatars appear in this screen.

## New-type candidates (accepted)
- **`chipFilter`** — a horizontally-scrollable, single-select row of pill chips, each owning its
  own full content list (mirrors `tabGroup`'s "fixture carries every option's content, selection
  is local state" shape, but renders as pills rather than an underlined tab strip — a genuinely
  different, common, reusable filter pattern, not a one-screen arrangement).

## Colour correction
The accent colour in the reference is a **deep forest/pine green** (the filled "All clinics"
chip, the "Confirmed" badge text, the selected bottom-nav indicator), not the teal-blue
originally guessed before any design reference existed. `:design-system` tokens are corrected to
match (see `DESIGN.md`).
