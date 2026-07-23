Request for proposal — patient booking app (iOS & Android)
 
*Issued by Riverside Family Health*
 
*TEST DATA — fictional scenario created for internal pilot testing of the Applied AI framework. Not a real client, engagement, or individual.*
 
# 1. Purpose
 
Riverside Family Health (RFH) is seeking a delivery partner to design and build a small, native-quality mobile app for iOS and Android that lets patients book, reschedule and cancel appointments across its three clinics, and receive appointment reminders.
 
# 2. Background
 
RFH operates three clinics (Riverside Central, Riverside North, Riverside East) using ClinicOS as its practice management system. Most bookings are currently taken by phone. RFH wants to reduce phone booking volume and no-shows with a mobile-first alternative, without replacing ClinicOS.
 
# 3. Scope of work
 
## In scope
 
- Patient-facing mobile app for iOS and Android (native or a single cross-platform codebase).
 
- Patient account creation and login (method to be confirmed — see open questions).
 
- View available appointment slots by clinic, practitioner and appointment type.
 
- Book, reschedule and cancel appointments.
 
- Push and/or SMS reminders ahead of appointments.
 
- One-way sync of app-originated bookings into ClinicOS.
 
## Out of scope for this release
 
- Video consultations or telehealth.
 
- Viewing clinical records, test results or prescriptions.
 
- Payments or billing.
 
- Full replacement of ClinicOS.
 
# 4. Functional requirements (high level)
 
## 4.1 Booking
 
- Patients shall be able to search available appointment slots by clinic and appointment type.
 
- Patients shall be able to book an available slot without phoning reception.
 
- **Open item: **whether all appointment types can be self-booked, or whether some require reception or clinical triage first, is still under discussion with the Clinical Director.
 
## 4.2 Reminders
 
- The app shall send a reminder ahead of each booked appointment.
 
- **Open item: **channel (push notification, SMS, or both) and timing (how far ahead) are not yet specified by the client.
 
## 4.3 Cancellations and rescheduling
 
- Patients shall be able to cancel or reschedule a booked appointment via the app.
 
- **Open item: **reception has requested a minimum notice period for cancellations; the policy and any resulting fee are not yet defined.
 
## 4.4 Multi-clinic handling
 
- The app must support all three Riverside clinics, each with different opening hours, practitioners and services.
 
- **Open item: **whether a patient selects a single "home" clinic once, or chooses per booking, is not yet confirmed.
 
# 5. Technical constraints
 
- ClinicOS exposes a limited integration API: appointment data syncs on a 15-minute batch cycle, not in real time. There is no confirmed webhook or real-time slot-hold mechanism.
 
- Any solution must account for the risk of a slot being double-booked between phone/walk-in bookings taken directly in ClinicOS and bookings made via the app during that sync window.
 
- RFH IT has not yet confirmed whether a sandbox or test instance of ClinicOS is available for the build phase.
 
# 6. Non-functional requirements
 
- The app must be usable by patients with limited digital literacy, given the clinics’ older patient demographic. RFH has not specified a target accessibility standard (for example, a WCAG conformance level).
 
- The app will handle personal and health-adjacent information (name, date of birth, contact details, appointment type, and Medicare number for some bookings). RFH has not yet confirmed which privacy or health-record obligations apply. Vendors should flag this as a risk in their proposal.
 
- Target supported OS versions, offline behaviour and performance targets are not specified — proposals should state their assumptions.
 
# 7. Evaluation criteria
 
- Relevant experience delivering healthcare or appointment-based consumer apps.
 
- Proposed approach to the ClinicOS integration constraint.
 
- Cost and timeline against the indicative budget and schedule.
 
- Approach to accessibility for an older patient demographic.
 
# 8. Timeline
 
- RFP responses due: 2 weeks from issue.
 
- Vendor selection: 1 week after responses close.
 
- Discovery kickoff: within 1 week of selection.
 
- Target pilot go-live: Riverside Central clinic, within approximately 11 weeks of kickoff.
 
# 9. Submission requirements
 
- Proposed approach and methodology.