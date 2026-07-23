**Screen Requirements — Upcoming Appointments**
 
RFH Patient Booking App
 
| **Document type** | Functional Requirements Specification — per-screen (Upcoming Appointments) |
| --- | --- |
| **Business domain** | Healthcare — general practice / patient appointment booking |
| **Intended readers** | Bilue delivery team (designers, developers, testers) |
| **Objective** | Specify requirements for the one screen in the RFH booking app with a produced design — Upcoming Appointments — so it can be broken into user stories, acceptance criteria and test cases. Other screens in the booking journey have not yet been designed and are listed separately as out of scope (§11). |
| **Status** | Todo |
| **Prepared by** | Sophie Kempe, Business Analyst, Bilue |
| **Date** | 16 July 2026 |
| **Sources** | S1 = Client Brief — Riverside Family Health; S2 = RFP — Patient Booking App (iOS & Android); S3 = Workshop Notes — Discovery Session 1 (3 Jun 2026); S4 = Stakeholder Interview Transcripts, Round 1 (9–11 Jun 2026); S5 = Functional Requirements Specification — RFH Booking App (16 Jul 2026); S6 = RFH Booking prototype — Upcoming Appointments (iOS/Android) |
 
| **⚠ Open Items — read before relying on this document** **Missing information (unconfirmed):** Appointment detail screen — no design produced yet; only the appointments list has been prototyped Empty state screen — no design produced yet Purpose of the "Messages" tab shown in bottom navigation — not described in any source Whether Riverside East needs to appear in the clinic filter (only "Central" and "North" chips are shown) Accessibility conformance standard (e.g. a WCAG level) this screen should target **Key assumptions (each is a risk if wrong):** The appointment detail and empty states follow the same visual pattern as the list view, since the design source describes all three as a shared walkthrough → Risk: if a different pattern is intended, this screen's detail/empty requirements need rework (Impact: M) The "Messages" tab is a placeholder or future-phase item, since no requirement source describes a messaging function → Risk: if it is in current scope, its functionality is entirely unspecified and unbuilt (Impact: M) The clinic filter chips ("All clinics / Central / North") reflect an interim or incomplete design state, not a decision to exclude Riverside East → Risk: if intentional, this conflicts with the three-clinic scope stated in the Client Brief and RFP (Impact: M) |
| --- |
 
# 1. Summary
 
Upcoming Appointments is the screen a Riverside Family Health (RFH) patient lands on after logging in, showing their confirmed appointments across RFH's three clinics as a filterable list. It is the only screen in the booking app that has an actual design to date — produced as a shared prototype for iOS and Android — and the design source itself describes the appointment detail view and empty state as part of the same walkthrough, though neither has been designed yet.
 
This document specifies requirements for this screen only. The rest of the booking journey — slot search, appointment-type and clinic selection, the triage gate, booking confirmation, rescheduling, cancellation, and login — is written up functionally in the existing Functional Requirements Specification (S5) but has no screen design produced, so it is out of scope for this document (see §11).
 
# 2. Screen Overview
 
| **Screen name** | Upcoming Appointments |
| --- | --- |
| **Platform** | iOS and Android — shared design pattern |
| **Primary actor** | Patient |
| **Entry point** | Default landing screen after login; also reachable via the "Appointments" item in bottom navigation |
| **States in scope here** | Populated list (designed) · Appointment detail (referenced by source, not designed) · Empty state (referenced by source, not designed) |
| **Source** | S5 §15 (Design Reference); S6 (prototype) |
 
# 3. Content & Layout (as designed)
 
The list-view state, as shown in the prototype, contains:
 
- A greeting header — "Hi, [patient name]" (shown as the patient's full name in the prototype, e.g. "Hi, Sarah Whitmore")
 
- Screen title — "Upcoming appointments"
 
- Clinic filter chips — "All clinics", "Central", "North" (Riverside East does not appear — see Open Items)
 
- Appointment cards, one per upcoming appointment, each showing: a date badge (month + day), time, appointment type, practitioner name, clinic name, and a status pill ("Confirmed" in all prototyped examples)
 
- Bottom navigation with four items: Appointments (active on this screen), Book, Messages, Profile
 
*Source: S6.*
 
# 4. Functional Requirements
 
| **ID** | **Requirement** | **Type** | **Priority** | **Source / notes** |
| --- | --- | --- | --- | --- |
| FR9 | The system shall display a patient's upcoming appointments as a list, showing date, time, appointment type, practitioner and clinic for each, filterable by clinic. AC: Given a patient has upcoming appointments, when they open the Appointments tab, then each appointment is shown as a card with date, time, type, practitioner and clinic, and a clinic filter is available. | Functional / UI-UX | P0 | S6. The prototype's clinic filter currently shows chips for "All clinics / Central / North" only — Riverside East does not appear. |
| FR10 | The system shall allow a patient to open an upcoming appointment from the list to view its full detail. | UI-UX | P0 | S5 §6; S6. No detail-screen design has been produced yet — only the list view has been prototyped. |
| FR11 | The system shall display a clear empty state when a patient has no upcoming appointments. | UI-UX | P0 | S5 §6; S6. No empty-state design has been produced yet. |
 
# 5. Data Requirements
 
Fields displayed on this screen, per the prototype:
 
| **Field** | **Shown as** | **Notes / source** |
| --- | --- | --- |
| Date | Date badge (month + day) | S6 |
| Time | Text (e.g. "9:20 AM") | S6 |
| Appointment type | Text (e.g. "Standard consult") | S6 |
| Practitioner | Text, prefixed "Dr." in all examples | S6 |
| Clinic | Text (e.g. "Riverside Central") | S6 |
| Status | Pill, "Confirmed" in all prototyped examples | S6. Whether other statuses (e.g. a provisional state while a booking is inside the 15-minute ClinicOS sync window per S5 BR2, or a cancelled state) need to display here is not addressed by any source — see Missing Information. |
 
# 6. Business Rules Applicable to This Screen
 
No business rule in the Functional Requirements Specification (S5, §7) directly governs this screen's filter or status-display logic. This is itself a gap: the prototype shows only a single status ("Confirmed"), and no source defines whether other statuses should ever appear here, or what determines which clinics appear as filter chips. See §12 (Missing Information).
 
# 7. Navigation & Actions
 
| **Action** | **Result** | **Source / notes** |
| --- | --- | --- |
| Tap an appointment card | Opens appointment detail for that appointment (FR10) | S5 §6; S6. Target screen has no design yet. |
| Select a clinic filter chip | Narrows the visible list to appointments at that clinic (FR9) | S6. Filter behaviour is visually implied by the prototype; no written acceptance criteria covers it beyond FR9's AC. |
| Tap "Book" in bottom navigation | Leaves this screen for the booking flow | S6. Booking flow is functionally specified in S5 but has no screen design — out of scope for this document (§11). |
| Tap "Messages" in bottom navigation | Not specified | S6. Purpose of this tab is unconfirmed — see Open Items. |
| Tap "Profile" in bottom navigation | Not specified | S6. Not addressed by any source. |
 
# 8. Security & Access
 
| **ID** | **Requirement** | **Source** |
| --- | --- | --- |
| SEC2 | A patient shall only be able to view appointments linked to their own ClinicOS patient record (or a family member's, where the account structure supports it). | S5 §10; S4 (Thompson) |
 
Note: whether this screen needs to show a family member's appointments alongside the patient's own is unconfirmed — no source describes the account model in enough detail to say. See Missing Information.
 
# 9. Non-Functional & Accessibility Requirements
 
| **ID** | **Requirement** | **Source** |
| --- | --- | --- |
| NFR1 | This screen must be usable by patients with limited digital literacy, given the clinics' patient demographic (~40% aged 60+): "big buttons, big text, not too many steps" per patient panel feedback. | S2; S4 (Thompson) |
| NFR2 | This screen must account for accessibility needs of an older, less digitally confident patient base. Conformance standard (e.g. a WCAG level) not defined. | S2; S3 |
| NFR5 | The status shown on this screen must reliably match what actually happened — Grace Thompson stated she and the wider patient panel would stop using, and recommend against, the app if a booking she made wasn't actually recorded as such. | S4 (Thompson) |
 
# 10. Assumptions & Risks
 
| **ID** | **Assumption** | **Risk if wrong** | **Impact** |
| --- | --- | --- | --- |
| A1 | The appointment detail and empty states will follow the same visual pattern as the designed list view. | If a different pattern is intended, detail/empty requirements captured against this screen need rework. | M |
| A2 (=A4, S5) | The "Messages" tab is a placeholder or future-phase item. | If it is in current scope, its functionality is entirely unspecified and unbuilt — an undiscovered scope item. | M |
| A3 (=A5, S5) | The clinic filter chips ("All clinics / Central / North") reflect an interim or incomplete design state, not a decision to exclude Riverside East. | If intentional, this conflicts with the three-clinic scope stated in the Client Brief and RFP. | M |
 
# 11. Out of Scope — Other Screens Not Yet Designed
 
The booking journey includes several other screens implied by the Functional Requirements Specification (S5), none of which have a design produced yet. They are listed here so the reader knows what's coming rather than assuming they've been overlooked; they are excluded from this document pending design work.
 
| **Implied screen** | **Related functional requirements** | **Status** |
| --- | --- | --- |
| Login / account creation | FR15 | Method not confirmed (password vs. biometric); no design |
| Clinic, appointment type & practitioner selection | FR1, FR6 | No design |
| Available slots / search results | FR1 | No design |
| Triage gate / alternative path | FR3, FR8 | Blocked on Dr Rahman's triage list; no design |
| Booking confirmation (data capture & review) | FR2, FR7 | No design |
| Reschedule flow | FR12 | No design |
| Cancellation flow | FR13 | No design |
 
*Source: S5 §15.*
 
# 12. Missing Information
 
- Appointment detail screen design
 
- Empty state screen design
 
- Purpose of the "Messages" tab, and whether it is in scope for this release
 
- Whether Riverside East needs to appear in the clinic filter
 
- Accessibility conformance standard (e.g. a WCAG level) this screen should target
 
- Whether appointment statuses other than "Confirmed" (e.g. a provisional state while a booking is inside the ClinicOS sync window, or a cancelled state) need to display on this screen
 
- Whether this screen needs to show a family member's appointments alongside the patient's own
 
# 13. Questions for the SME
 
- Design: When will the appointment detail and empty state designs be produced, and will they follow the same visual pattern as the list view?
 
- Design / RFH: Is the "Messages" tab in scope for this release, and if so, what is its purpose?
 
- RFH / Design: Does the clinic filter need to include Riverside East?
 
- RFH: What accessibility conformance standard should this screen target?
 
- Delivery team: Should this screen display appointment statuses beyond "Confirmed" — for example, a provisional state for bookings still inside the 15-minute ClinicOS sync window?
 
- RFH: Does this screen need to support viewing a family member's appointments?