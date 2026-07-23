Discovery workshop 1 — current-state booking process
 
*Riverside Family Health patient booking app*
 
*TEST DATA — fictional scenario created for internal pilot testing of the Applied AI framework. Not a real client, engagement, or individual.*
 
**Date: **3 June 2026, 10:00–11:30
 
**Location: **Riverside Central clinic, meeting room 2 (+ two attendees remote)
 
**Facilitator: **Elena Vasquez, Service Designer (Bilue)
 
**Note-taker: **Sophie Kempe, Business Analyst (Bilue)
 
**Attendees: **Priya Nair (Practice Manager), Danny Cho (Reception Team Lead, Riverside Central), Dr Aisha Rahman (Clinical Director), Marcus Webb (Bluegum Health Systems / ClinicOS vendor)
 
# Agenda
 
- Walkthrough of current booking process (phone, walk-in, ClinicOS portal)
 
- Pain points in the current process
 
- Discussion: what can be self-booked via the app
 
- Discussion: notifications and reminders
 
- Discussion: multi-clinic handling
 
- Next steps
 
# 1. Current process walkthrough
 
- Danny walked through the current phone booking flow: patient calls, reception looks up availability in ClinicOS, confirms a slot, and manually notes appointment type and any special requirements.
 
- Walk-ins are fitted into gaps by reception on the day; these aren’t visible in any external system in advance.
 
- ClinicOS’s own web portal exists but is rarely used — patients find it clunky, and reception estimates roughly 90% of bookings still come by phone.
 
# 2. Pain points raised
 
**Danny: **“We’re on the phone constantly for stuff that should take two taps — rebooking a standard follow-up, cancelling because someone’s sick.” Wants the app to take on as much routine booking as possible.
 
**Priya: **Agreed — call volume is the main driver for this project.
 
**Dr Rahman: **Raised that not all appointment types are routine. New patient consults, and some mental health and chronic disease management appointments, currently go through a short phone triage before booking, to confirm the patient is booked with the right practitioner and enough time is allocated. She does not want the app to allow open self-booking for these appointment types without some form of triage step.
 
**Priya: **Pushed back that adding a triage step for some appointment types “defeats the purpose” of reducing phone volume, and asked whether triage could happen after booking instead.
 
*Dr Rahman did not agree to that, and said clinical sign-off would be needed either way. This was not resolved in the session.*
 
- **Action: **Dr Rahman to provide a list of appointment types that require triage, by the next workshop. Not yet received as of these notes.
 
# 3. Self-booking scope — decision
 
- Decided: standard follow-up and other routine appointment types can be self-booked via the app.
 
- **Not yet decided: **which appointment types count as "standard" versus requiring triage. See action above.
 
# 4. Reminders and notifications
 
- General agreement that a reminder is wanted to reduce no-shows.
 
- Danny prefers SMS, since a portion of the older patient base doesn’t reliably check app push notifications.
 
- Marcus noted ClinicOS itself doesn’t currently send patient SMS reminders — this would be new functionality, not something to integrate with.
 
- **Open question: **no agreement reached on timing (how far ahead) or on push vs SMS vs both.
 
# 5. Multi-clinic handling
 
- Each of the three clinics has different opening hours, and only some practitioners work across multiple sites.
 
- Priya suggested patients pick a "home clinic" during sign-up to simplify the experience.
 
- Danny noted many patients — especially families — book across more than one clinic depending on which has the earliest slot, and a fixed "home clinic" might not reflect real behaviour.
 
*No decision reached. Flagged for follow-up with Grace Thompson (patient panel) in her scheduled interview.*
 
# 6. Integration / technical constraint
 
- Marcus confirmed ClinicOS’s appointment data syncs to external systems on a 15-minute batch, with no current webhook or real-time hold mechanism.
 
- This means a slot could theoretically be booked in the app and by phone within the same sync window, risking a double-booking.
 
- **Action: **Marcus to check with Bluegum Health Systems whether a faster sync or short-term slot hold is technically possible, and report back. No update at time of writing.
 
# 7. Accessibility
 
**Priya: **“We need it to be easy for our older patients” — no specific standard or requirement was defined in this session.
 
*Agreed this needs dedicated discussion with Grace Thompson.*
 
# Next steps / open actions
 
- Dr Rahman: provide list of appointment types requiring triage.
 
- Marcus: confirm ClinicOS sync/hold options.
 
- Follow-up interviews scheduled with Dr Rahman, Danny, Priya and Grace Thompson to go deeper on individual concerns.
 
- Accessibility requirements to be defined following the patient panel interview.