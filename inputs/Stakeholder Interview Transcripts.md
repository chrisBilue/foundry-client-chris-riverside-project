Stakeholder interview transcripts
 
*Riverside Family Health patient booking app · Round 1*
 
*TEST DATA — fictional scenario created for internal pilot testing of the Applied AI framework. Not a real client, engagement, or individual.*
 
*Interviews conducted by Elena Vasquez (Service Designer, Bilue). Sophie Kempe (Business Analyst, Bilue) shadowing and note-taking. Lightly edited for length; filler removed.*
 
# Interview 1 — Priya Nair, Practice Manager
 
**Date: **9 June 2026, 30 minutes, Riverside Central
 
**Elena: **What’s the outcome that would make this project a success for you?
 
**Priya: **Honestly, fewer phone calls at reception for basic bookings. If patients can book, reschedule or cancel themselves, that frees up my team for everything else. And fewer no-shows — every empty slot is lost revenue and a missed appointment for someone else who wanted it.
 
**Elena: **Do you have a number in mind — how much of a reduction?
 
**Priya: **Not a specific number yet, I’d need to look at our call logs properly. Let’s come back to that.
 
**Elena: **Dr Rahman mentioned some appointment types need a triage step before booking. How does that sit with the goal of reducing calls?
 
**Priya: **That’s the tension, isn’t it. I understand her concern, but if half our appointment types still need a phone call, we haven’t solved the problem. I’d rather find a way to do a lighter-touch check — maybe a few questions in the app itself — than keep a phone step for anything.
 
**Elena: **And if clinical sign-off says that’s not acceptable for certain appointment types?
 
**Priya: **Then we’ll need to scope those out of self-booking for this release, I suppose. I’d want that to be as small a list as possible.
 
**Elena: **On reminders — SMS, push, or both?
 
**Priya: **Whatever gets read. I’ll defer to Danny on that, he knows the patient base better than I do day to day.
 
# Interview 2 — Danny Cho, Reception Team Lead
 
**Date: **9 June 2026, 30 minutes, Riverside Central
 
**Elena: **Walk me through a typical morning at reception.
 
**Danny: **Phones start the second we open. A lot of it is routine — "can I move my Thursday appointment," "I need to cancel," "what time is my appointment again." If even half of that moved to an app, it’d change our mornings completely.
 
**Elena: **What worries you about moving booking into an app?
 
**Danny: **Double-booking. If someone books on the app at the same time I’m booking the same slot over the phone, and the systems don’t talk to each other fast enough, we end up with two patients turning up for one slot. That’s happened before with a different system years ago and it was a nightmare for the practitioner and both patients.
 
**Elena: **Marcus mentioned ClinicOS syncs every 15 minutes rather than instantly. Is that something you can work with?
 
**Danny: **Fifteen minutes is a long time at 9am on a Monday. I’d want to understand exactly how the app decides what’s available before I’m comfortable. Otherwise we’re back to unpicking double bookings by phone anyway, which is worse than what we have now.
 
**Elena: **On reminders — what’s worked for your patients in the past?
 
**Danny: **SMS, definitely, for a good chunk of our patients. A lot of our regulars, especially the older ones, don’t have notifications turned on for random apps, but they’ll read a text. I wouldn’t rely on push alone.
 
**Elena: **How far ahead should the reminder land?
 
**Danny: **We used to do a call the day before for some patients — that worked well. I’d say at least 24 hours, maybe a second one closer to the time, but I haven’t really thought it through properly.
 
**Elena: **Last one — cancellations. Should there be a cut-off?
 
**Danny: **Yes — if someone cancels ten minutes before, that slot’s gone anyway. I’d want at least a few hours’ notice required, but I don’t know if we’d actually charge for it or just flag it. That’s probably a Priya decision.
 
# Interview 3 — Dr Aisha Rahman, Clinical Director
 
**Date: **10 June 2026, 25 minutes, Riverside Central
 
**Elena: **What’s your main concern with letting patients self-book through the app?
 
**Dr Rahman: **Safety, mainly. A phone triage isn’t just admin — for a new patient, or someone booking for a mental health review or a chronic disease management plan, we’re making sure they see the right practitioner, with enough time allocated, and that anything urgent gets flagged before it becomes an appointment slot rather than a same-day concern. An app can’t make that judgement.
 
**Elena: **Priya raised the idea of a lighter-touch check inside the app instead of a phone call — a few questions before booking. Would that address your concern?
 
**Dr Rahman: **It might, for some categories, but I’d need to see exactly what’s being asked and who reviews the answer before I’d sign off on any appointment type moving to self-booking. I’m not comfortable with a blanket answer today.
 
**Elena: **Could you send through the list of appointment types you’d want to keep behind triage?
 
**Dr Rahman: **Yes, I’ll get that to you. Off the top of my head: new patient consults, mental health reviews, and chronic disease management plans. There may be one or two others once I’ve gone through the appointment type list properly.
 
**Elena: **And for appointment types outside that list — standard follow-ups, for example — you’re comfortable with open self-booking?
 
**Dr Rahman: **Yes, those are genuinely routine. My concern is specifically the categories I mentioned.
 
# Interview 4 — Grace Thompson, Patient Advisory Panel
 
**Date: **11 June 2026, 20 minutes, phone
 
**Elena: **How do you currently book your appointments?
 
**Grace: **I ring up. I did try the website once and gave up — too many steps, and the text was tiny on my phone.
 
**Elena: **What would make an app easier for you than that website was?
 
**Grace: **Big buttons, big text, and not too many steps. And please don’t make me create yet another password I’ll forget. If it could just call up like the banking app does with my fingerprint, that would help enormously.
 
**Elena: **Do you have friends or family who’d use this, and how do they usually get help with things like this if they get stuck?
 
**Grace: **Most of us at the panel would want to try it, but honestly, if we get stuck, we ring reception. I’d be upset if the app became the only way to book — please keep the phone option. Not everyone my age wants to, or can, use a phone app.
 
**Elena: **On which clinic to book at — would you want to pick one "home" clinic, or choose each time?
 
**Grace: **I mostly go to Riverside Central, but my daughter takes my grandson to Riverside East because it’s closer to her work, and sometimes she’ll book me in there too if Central’s full. So for me, one clinic is fine, but I don’t think that’s true for everyone.
 
**Elena: **Anything else that would make you trust this app?
 
**Grace: **Just that it works properly. If I book something and turn up and it’s not actually booked, I won’t use it again, and I’ll tell everyone at the panel not to either.