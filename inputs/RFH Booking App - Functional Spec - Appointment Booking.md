**Riverside Family Health — Patient Booking App**
 
**Functional Specification — Appointment Booking**
 
*TEST DATA — fictional scenario created for internal pilot testing of Bilue**'**s Applied AI framework. Riverside Family Health, all named stakeholders and all referenced source documents (client brief, RFP, workshop notes, interview transcripts) are fabricated. No real client, engagement or individual is involved.*
 
| **Status** | Draft — for delivery team review |
| --- | --- |
| **Prepared by** | Sophie Kempe, Business Analyst, Bilue |
| **Date** | 16 July 2026 |
| **Audience** | Bilue delivery team |
| **Related documents** | Client Brief – Riverside Family Health; RFP – Patient Booking App (iOS & Android); Discovery Workshop 1 notes (3 June 2026); Stakeholder Interview Transcripts, Round 1; RFH Booking prototype — Upcoming appointments (iOS/Android) |
 
# **1. Overview**
 
This document specifies the appointment booking function of the Riverside Family Health (RFH) patient booking app — the mobile app that will let patients across RFH's three clinics view, book, reschedule and cancel appointments and receive reminders, sitting alongside RFH's existing practice management system, ClinicOS, rather than replacing it.
 
Booking is the core function this app exists to deliver. RFH currently takes an estimated 90% of appointment bookings by phone, which occupies reception staff on routine transactions and contributes to a 12% no-show rate. This feature is what absorbs routine bookings away from the phone and into the app.
 
This spec covers appointment booking only. Reminders, rescheduling and cancellation, the home-clinic-versus-per-booking decision, and accessibility conformance are tracked as separate work and are referenced here only where they directly affect the booking flow.
 
# **2. Scope**
 
## **In scope**
 
- Patient search of available appointment slots by clinic, practitioner and appointment type.
 
- Booking of an available slot.
 
- Gating of appointment types between open self-booking and a form of triage, per clinical governance requirements.
 
- One-way sync of app-originated bookings into ClinicOS.
 
- Handling of the double-booking risk created by ClinicOS's batch sync.
 
## **Out of scope for this document (tracked separately)**
 
- Reminder channel, timing and content.
 
- Rescheduling and cancellation, including any cancellation notice period or fee.
 
- Final resolution of home clinic vs. per-booking clinic selection — flagged here where it touches the booking flow (see Section 5, FR6) but not resolved in this document.
 
- Accessibility conformance standard.
 
## **Not yet resolved — a dependency of booking, not an exclusion**
 
Patient account creation and login method. The RFP leaves this “to be confirmed,” and patient panel feedback (Grace Thompson) indicates a strong preference for biometric login over creating another password. Booking cannot be fully specified until an identity and authentication approach is agreed, since every booking needs to be attributable to a patient record in ClinicOS.
 
# **3. Actors**
 
- **Patient (primary) — **searches for and books their own or a family member's appointment.
 
- **Reception staff (indirect) — **don't initiate app bookings, but need app-originated bookings to appear correctly and promptly in ClinicOS.
 
- **Clinical Director, Dr Aisha Rahman — **governance owner; her sign-off determines which appointment types may be self-booked.
 
- **Practice Manager, Priya Nair — **commercial sponsor; wants as few appointment types as possible excluded from self-booking.
 
# **4. User stories**
 
- As a patient, I want to search available appointment slots by clinic, practitioner and appointment type, so that I can find a time that suits me without phoning reception.
 
- As a patient booking a routine appointment type, I want to book an available slot directly in the app, so that I don't need to speak to reception at all.
 
- As a patient booking an appointment type that requires triage, I want to be told clearly that I can't self-book and what to do instead, so that I'm not left confused when a slot isn't bookable the normal way.
 
- As reception staff, I want every app-originated booking to appear in ClinicOS, so that I have one accurate view of the day's schedule regardless of how a patient booked.
 
- As the Clinical Director, I want appointment types I've flagged as requiring triage to be blocked from open self-booking until I've signed off on an alternative, so that clinical safety isn't compromised by the app.
 
# **5. Functional requirements**
 
Requirements are categorised Must-have (P0), Should-have (P1) or Could-have (P2). Acceptance criteria are written Given/When/Then so they map directly to test cases.
 
## **P0 — Must have**
 
**FR1 — Search availability. **Patients shall be able to search for available appointment slots, filtered by clinic, appointment type and, optionally, practitioner.
 
AC: Given a patient has opened the booking flow, when they select a clinic and appointment type, then only slots at that clinic matching that appointment type are shown as available.
 
*Source: RFP §4.1; Workshop Notes §1*
 
**FR2 — Book a routine appointment. **Patients shall be able to book an available slot for any appointment type classified as routine, without contacting reception.
 
AC: Given a slot is available and its appointment type is classified as routine, when the patient selects and confirms it, then the appointment is booked and the patient sees a confirmed booking (matching the “Confirmed” status shown in the Upcoming Appointments prototype — see Section 9).
 
*Source: Client Brief §4; Workshop Notes §3 (self-booking scope decision)*
 
**FR3 — Gate triage-required appointment types. **The app shall prevent open self-booking for appointment types Dr Rahman has classified as requiring triage.
 
AC: Given an appointment type is classified as triage-required, when a patient attempts to book it, then the app does not allow a direct booking and instead directs the patient to the agreed alternative path.
 
**Status — open: **Dr Rahman's list of appointment types requiring triage was due at the first workshop (3 June 2026) and has not yet been received. She has provisionally named new patient consults, mental health reviews and chronic disease management plans, with “one or two others” still to be confirmed. The mechanism itself — phone triage vs. an in-app questionnaire — is also unresolved; Dr Rahman has not agreed to an in-app substitute. This is a blocking dependency for finalising FR3.
 
*Source: Workshop Notes §2–3; Interview Transcripts (Dr Rahman, Priya Nair)*
 
**FR4 — Sync bookings to ClinicOS. **Every app-originated booking shall be written to ClinicOS so reception has a single, accurate schedule.
 
AC: Given a booking is confirmed in the app, when the next ClinicOS sync cycle runs, then the booking appears in ClinicOS against the correct clinic, practitioner and slot.
 
*Source: RFP §3 (in scope)*
 
**FR5 — Manage double-booking risk. **The booking flow shall account for the risk that a slot booked in the app is also taken by phone or walk-in directly in ClinicOS within the same sync window.
 
AC: Given a slot is booked in the app, when the ClinicOS sync detects the same slot was also booked directly within the preceding cycle, then the conflict is flagged for reception rather than silently resolved.
 
**Status — open: **ClinicOS syncs on a 15-minute batch cycle with no confirmed webhook or real-time hold. Marcus Webb (Bluegum Health Systems) was asked at the 3 June workshop to confirm whether a faster sync or short-term slot hold is technically possible; no response has been received. See Section 8.
 
*Source: RFP §5; Workshop Notes §6; Interview Transcripts (Danny Cho)*
 
## **P1 — Should have**
 
**FR6 — Clinic and practitioner selection. **Patients shall select a clinic and, where relevant, a practitioner as part of booking.
 
AC: Given a patient is booking, when they reach the clinic-selection step, then they can choose from RFH's three clinics (Central, North, East) and see only practitioners who work at the selected clinic.
 
**Status — open: **Whether this defaults to a single “home clinic” per patient or is chosen fresh each booking is unresolved. Priya Nair favours a home clinic for simplicity; Danny Cho and Grace Thompson's feedback both suggest patients and families book across more than one clinic. Flagged for follow-up with Grace Thompson; not yet actioned as of the interview transcripts.
 
*Source: Workshop Notes §5; Interview Transcripts (Danny Cho, Grace Thompson)*
 
**FR7 — Capture required booking data. **The app shall capture the patient details ClinicOS needs to record a booking.
 
AC: Given a patient is completing a booking, when they confirm it, then name, date of birth, contact details and appointment type have been captured, and Medicare number has been captured where the appointment type requires it.
 
**Status — open: **RFP §6 notes a Medicare number is needed “for some bookings” but RFH has not specified which appointment types. RFH also has not confirmed which privacy or health-record obligations apply to this data; the RFP flags this as a risk for the delivery team to carry, not something to assume is resolved.
 
*Source: RFP §6*
 
## **P2 — Could have / future**
 
**FR8 — In-app triage questionnaire. **As an alternative to phone triage, the app could present a short set of questions for triage-required appointment types, reviewed before the booking is finalised.
 
Proposed by Priya Nair as a way to avoid re-introducing a phone step. Dr Rahman has said this “might” address her concern for some categories, but has explicitly declined to give a blanket sign-off without seeing the exact questions and who reviews the answers. Not to be built without her sign-off.
 
*Source: Interview Transcripts (Priya Nair, Dr Rahman)*
 
# **6. Business rules**
 
- **BR1. **Appointment types are classified as either routine (open self-booking) or triage-required (blocked pending an agreed alternative). Recommendation: until Dr Rahman's list is finalised, treat any appointment type not yet explicitly classified as routine as triage-required by default — the cost of wrongly gating a routine appointment is a phone call; the cost of wrongly opening a triage appointment is a clinical safety gap.
 
- **BR2. **A slot booked via the app is not guaranteed to be reflected in ClinicOS for up to 15 minutes (the current batch sync cycle). Any booking made in that window is provisional until sync completes.
 
- **BR3. **A Medicare number is required at time of booking for appointment types RFH has not yet specified (see FR7).
 
# **7. Data fields**
 
| **Field** | **Required at booking** | **Notes / source** |
| --- | --- | --- |
| Patient name | Yes | RFP §6 |
| Date of birth | Yes | RFP §6 |
| Contact details (phone/email) | Yes | RFP §6 |
| Appointment type | Yes | Drives BR1 gating |
| Clinic | Yes | See FR6 — home clinic vs. per-booking not yet resolved |
| Practitioner | Where applicable | Whether all appointment types require a named practitioner is unconfirmed |
| Medicare number | Conditional | Which appointment types require it is unconfirmed — RFP §6 |
 
# **8. Integration and technical constraints**
 
ClinicOS (vendor: Bluegum Health Systems) is RFH's practice management system for scheduling, records and billing. Its integration API syncs appointment data on a 15-minute batch cycle; there is no confirmed webhook or real-time slot-hold mechanism. This is the primary technical constraint on the booking function: a slot shown as available in the app can be taken by a phone or walk-in booking made directly in ClinicOS before the next sync, creating a double-booking.
 
Marcus Webb (Bluegum Health Systems) was asked at the 3 June workshop to confirm whether a faster sync or a short-term slot hold is technically feasible. No update has been received. Until that answer lands, we recommend the delivery team design against the current stated constraint — 15-minute batch, no real-time hold — rather than assuming a fix will arrive, and build explicit conflict detection with a reception-facing flag for any slot booked in the app that ClinicOS later shows as already taken, rather than relying on prevention alone. This also avoids rework if Marcus's answer turns out to be no.
 
RFH IT has also not confirmed whether a sandbox or test instance of ClinicOS will be available for the build phase — a dependency for integration testing that sits outside booking's functional requirements but affects delivery.
 
# **9. Design reference**
 
One prototype screen has been received to date: “Upcoming appointments,” shown for both iOS and Android as a shared pattern (the appointments list, appointment detail and empty state share the same walkthrough). It shows a patient's confirmed appointments as cards — date, time, appointment type, practitioner and clinic — a clinic filter (“All clinics” / “Central” / “North”), and bottom navigation with a dedicated “Book” tab alongside Appointments, Messages and Profile.
 
This is the post-booking list view, not the booking flow itself. No design has yet been produced for slot search, appointment-type selection, clinic or practitioner selection, or any triage step — these are the screens FR1, FR3 and FR6 above depend on, and design work should be sequenced accordingly.
 
# **10. Open questions**
 
| **Question** | **Owner** | **Status** |
| --- | --- | --- |
| Final list of appointment types requiring triage | Dr Aisha Rahman | Outstanding since the 3 June workshop |
| Whether a faster ClinicOS sync or short-term slot hold is feasible | Marcus Webb (Bluegum Health Systems) | Outstanding since the 3 June workshop |
| Whether an in-app triage questionnaire can substitute for phone triage, for any appointment type | Dr Aisha Rahman, with Priya Nair | Unresolved — no blanket sign-off given |
| Home clinic vs. per-booking clinic selection | Design, informed by Grace Thompson (Patient Advisory Panel) | Flagged for follow-up, not yet actioned |
| Which appointment types require a Medicare number at booking | Priya Nair (RFH) | Not yet specified |
| Which privacy / health-record obligations apply to data captured at booking | Priya Nair (RFH); legal / compliance | Not yet confirmed — flagged as a risk in the RFP |
| Patient account creation and login method | RFH and Bilue delivery team | RFP states “to be confirmed”; patient panel prefers biometric over a new password |
 
# **11. Risks**
 
| **Risk** | **Likelihood** | **Impact** | **Mitigation** |
| --- | --- | --- | --- |
| Double-booking during the ClinicOS sync window | Medium–High | High — patient and practitioner turn up to a taken slot; reception rework | Build conflict detection and a reception-facing flag regardless of Marcus Webb's answer; don't rely on prevention alone |
| Dr Rahman's triage list lands late, or the in-app questionnaire isn't signed off | Medium | High — FR3 can't be finalised, blocking a core booking rule | Default unclassified appointment types to triage-required (BR1) so build can proceed on routine types first |
| Scope disagreement between Priya Nair (minimise exclusions) and Dr Rahman (clinical safety) resurfaces late | Medium | Medium — rework if resolved after build starts | Escalate for a joint decision before FR3 is built, rather than assuming either party's position |
 
# **12. Timeline considerations**
 
The indicative build phase is 8 weeks per the Client Brief, targeting a pilot go-live at Riverside Central ahead of wider rollout; the RFP frames this as roughly 11 weeks from kickoff to pilot go-live. Booking is core-path functionality — the two outstanding actions from the first workshop (Dr Rahman's triage list, Marcus Webb's sync confirmation) sit on the critical path for FR3 and FR5 respectively, and neither currently has a committed return date. We recommend flagging both as delivery risks now rather than waiting for them to block a sprint.