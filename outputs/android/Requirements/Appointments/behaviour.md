# Appointments — behaviour spec (from real discovery documents)

## Sources
`RFH Booking App - Functional Spec - Appointment Booking.md`, `RFP - Patient Booking App.md`,
`Workshop Notes - Discovery Session 1.md`, `Stakeholder Interview Transcripts.md` (all in
`project/inputs/`).

## Route
`appointments` — the initial/first tab, per the design PDF's bottom nav (confirmed, not just
assumed: Appointments, Book, Messages, Profile in that order).

## What this screen is — and, deliberately, is not

The functional spec (§9, Design reference) is explicit: the one prototype received is **"the
post-booking list view, not the booking flow itself."** It also explicitly scopes reminders,
rescheduling and cancellation as **"tracked as separate work"** outside this document. Two things
follow, and both are deliberate scope decisions, not omissions:

1. **No reschedule / cancel / join-call actions on this screen.** They were present in an earlier,
   pre-discovery placeholder build of this app; they are removed now because (a) no design exists
   for how rescheduling/cancellation should work in the app yet, (b) the notice-period/fee policy
   is an open question (Danny Cho interview: "a few hours' notice... I don't know if we'd charge
   for it"), and (c) inventing the interaction ahead of a design would very likely contradict
   whatever gets designed once that work happens. Building to unresolved scope is a defect, not
   thoroughness.
2. **No telehealth / video-call anything.** RFP §3 explicitly lists "Video consultations or
   telehealth" under **out of scope for this release**. An earlier placeholder build invented a
   "Join video call" button — that directly contradicted the RFP and has been removed.

Cards are therefore **non-interactive** in this fixture (no `action` field) — informational
display only, matching exactly what the one available design shows.

## Data (as shown in the design; three appointments, one patient)

`Appointment` (fixture-side concept only): `date, time, appointmentType, practitioner, clinic,
status`. All three sample appointments carry `status = "Confirmed"` — the design shows no other
status value, so no other `badge` tone is exercised by this fixture (unlike an earlier
placeholder build that invented "Pending"/"Completed"/"Cancelled" appointments with no design
basis).

## Clinic filter — interactive element → behaviour

| Element | Behaviour | Native handler |
|---|---|---|
| `chipFilter` (All clinics / Central / North / East) | **Local UI state**, exactly like `tabGroup`'s tab selection — never a dispatched `Action`, never a new fetch. The fixture already carries every clinic's full card list (see visual-spec's per-group table); selecting a chip just changes which group is visible. | Handled entirely inside `ChipFilterRenderer` — no engine/ViewModel involvement. |

No other element on this screen is interactive.

## Why a mock patient name ("Sarah Whitmore") and no login

Patient account creation and login method is an explicit open dependency (functional spec,
"Not yet resolved — a dependency of booking, not an exclusion": *"Booking cannot be fully
specified until an identity and authentication approach is agreed."*) and Grace Thompson's
interview surfaces a strong preference for biometric login over a new password. None of that is
resolved, so this screen — like the design mock it's transcribed from — shows a hardcoded greeting
for a single demo patient rather than inventing an auth flow. This is a known, explicit gap, not
an oversight: the moment identity/auth is decided, the greeting becomes real data from that
system, and the `ScreenService` swap (mock → real) is exactly the seam designed for that (see
`ARCHITECTURE.md`).

## States
- `Loading` — full-screen spinner (engine-level `UiState`).
- `Content` — the fixture above.
- `Error` — engine-level retry state; exercised by tests only, the mock service never errors.

## Empty state
Per-clinic-group empty state (e.g. selecting "East", which has zero appointments in this sample
data): `emptyState` — heading "No upcoming appointments", body text, and a "Book an appointment"
button (`navigate{route:"book"}`) — this button is safe to keep (it only points at a tab that
already exists in the shell) unlike the removed reschedule/cancel/join-call actions, which would
have required inventing behaviour with no spec or design backing it.

## Explicitly out of scope for this tab, tracked elsewhere (do not build ahead of these)
- Slot search, appointment-type selection, clinic/practitioner selection, and any triage step
  (functional spec §9: "No design has yet been produced for slot search, appointment-type
  selection, clinic or practitioner selection, or any triage step") — these belong to the **Book**
  tab, not Appointments, and Book remains a stub in this task per `requirements/requirements.md`.
- The triage gating rule (BR1/FR3) — Dr Rahman's list of triage-required appointment types is an
  outstanding dependency (Workshop Notes §2–3; Interview 3). Not relevant to a read-only
  appointments list, but load-bearing context for whoever builds Book next.
- ClinicOS double-booking/sync-conflict handling (FR5) — a booking-flow concern, not a
  list-display concern.
