# Brainverse — Learning App

A playful, mission-based learning app inspired by the engagement of language-learning apps, with its own identity and learning loop.

## Core idea
**Learn. Explore. Level Up.** Learners travel through themed worlds, complete short interactive lessons, earn XP, unlock badges, and challenge a weekly Boss Quiz.

## What makes it different
- **World map, not a plain course list:** Math Mountain, Word Woods, Science Station, Code City, and Curious Galaxy.
- **Story missions:** lessons are framed as small quests with a clear goal.
- **Boss battles:** mixed-question challenges test understanding after a set of lessons.
- **Streak freeze earned through play:** complete a weekly review to earn a safety token.
- **Mistake garden:** missed questions become a personal review set, so errors turn into progress.
- **Energy-free learning:** no paywall-like hearts that stop a learner from practising.

## Prototype (Stage 1)
A responsive web prototype with a home dashboard, world selection, mission progress, XP, streak, and interactive sample quiz. Progress is stored locally in the browser.

## Run
Open `index.html` in a browser. No build tools or dependencies are required.

## Roadmap
1. Stage 1 — clickable responsive prototype.
2. Stage 2 — lesson engine, question types, and review garden.
3. Stage 3 — accounts, cloud progress, and content management.
4. Stage 4 — audio, accessibility, reminders, and richer world maps.

## Current prototype features
- Five themed learning worlds with three chapters each.
- Easy, Normal, and Hard chapter pass rules with XP multipliers.
- Chapter unlock progress saved in the browser.
- Daily quests: complete a chapter, answer five questions correctly, and earn 40 XP.
- A 30 XP daily completion bonus.
- Weekly solo tournament with Bronze, Silver, and Gold XP milestones.
- Quest and tournament progress are stored locally on the device.

## Stage 9 limitation
The weekly tournament is currently a solo, device-local feature. It is not an online leaderboard and does not yet connect players. Online rankings and multiplayer require a configured cloud backend and authenticated player records.


## Stage 10 — Audio & speaking practice
- Browser text-to-speech can read lesson questions and answer choices aloud.
- Word Woods includes optional microphone speaking practice with a best-effort transcript match.
- Correct and incorrect answers play short generated sound cues; sound effects can be muted.
- Audio features are progressive enhancements: support varies by browser/device. Microphone practice may require permission and an HTTPS page; the app does not upload microphone audio.


## Stage 11 — Interactive story adventures
- Each of the five learning worlds has its own short branching story.
- Learners make three knowledge-based decisions; each choice gives immediate feedback.
- The final story ending reflects the learner's result.
- First-time completion in each world awards 15 XP; best scores and completion are saved locally.
- Story progress is device-local and currently does not sync to the cloud.


## Stage 12 — Learning Arena (local multiplayer)
- Added a two-player pass-and-play Brain Battle on one device.
- Each duel has five rounds (ten turns), alternating players and awarding 10 points for each correct answer.
- Includes player names, live scorecards, answer feedback, final result and replay via a new duel.
- This is real local multiplayer, but it is not online matchmaking. Online rooms, invite codes, shared live scores and friend leaderboards remain pending until the Supabase project is configured and Realtime/database policies are set up.


## Stage 13 — Streak calendar & study reminders
- Added a 28-day activity calendar that marks days when a learner completes a lesson.
- Tracks current streak, best streak and total active learning days using local device storage.
- Added a daily reminder time setting with an in-page reminder and optional browser notification when permission is already granted.
- Reminder checks work only while the app page remains open; background push notifications are not included.


## Stage 14 — Smart Adaptive Learning Coach
- Added a per-world learning coach that reviews up to the last three chapter results to recommend Easy, Normal or Hard.
- The recommendation is based on recent answer accuracy: below 60% suggests Easy, 60–84% suggests Normal, and 85% or higher suggests Hard.
- Learners can apply the recommendation with one tap; they remain free to choose another difficulty.
- Recent results are saved locally per learning world. This is transparent rule-based adaptation, not a connected generative AI service.


## Stage 15 — Creator Studio
- Added a custom quiz builder with title, learning world, question, two to four answer choices, and correct-answer selection.
- Learners can save quizzes locally, add questions, play saved quizzes, see their score, and delete quizzes.
- Added share-code export and import so friends can exchange quizzes by copying and sending a text code.
- Custom quiz data is stored in the browser on the current device. Online public quiz libraries and cloud sync for creator content are not enabled yet.
- Company / publisher branding: **Play9bit Global**.


## Stage 16 — Community Learning Hub (local prototype)
- Added a community feed with starter challenges across the five learning worlds.
- Learners can publish their own challenges, filter the feed by world, like posts, and add comments.
- Added a shortcut to publish the latest saved Creator Studio quiz as a community post with an importable quiz code.
- Posts, likes and comments are currently stored only in the browser on this device. They are not public or synced to other users.
- A real public community still needs the configured cloud backend, user profiles, database access policies, moderation, reporting and abuse-prevention controls.
- Company / publisher: **Play9bit Global**.


## Stage 17 — Brainverse Study Companion (offline prototype)
- Added a Study Buddy panel where learners select a world and ask for help with a topic.
- Includes built-in explanations, worked examples and study tips for selected English, maths, science, coding and general-knowledge concepts.
- Example-topic shortcuts are provided, and the helper follows world changes from the learning map.
- Questions are processed in the browser using a small rule-based topic guide; they are not sent to a server.
- This is not a generative AI chatbot and does not require an API key. Wider topic coverage and any future AI integration need a separately secured backend.
- Company / publisher: **Play9bit Global**.


## Stage 18 — Daily Challenge 2.0: Brain Sprint
- Added a three-question daily mini challenge that rotates through the five learning worlds based on the local calendar date.
- Each correct answer earns 5 XP; a perfect 3/3 run earns an additional 10 XP (up to 25 XP total).
- Answers and progress are saved locally so the learner can resume the same day's challenge after reloading.
- Once completed, the reward is claimed only once for that date on that browser/device. A new challenge appears on the next local calendar day.
- Daily challenge history and rewards are device-local; this feature is not yet synced to a cloud account.
- Company / publisher: **Play9bit Global**.


## Stage 19 — Learning Battle Pass (free local prototype)
- Added an eight-tier XP milestone track with free coin rewards, a milestone badge and three unlockable explorer accessories.
- Learners claim each unlocked reward once; claim records and accessory inventory are saved locally to prevent duplicate payouts after reloads.
- Added accessory equipping and a mobile-friendly two-column reward track.
- The track reads the existing Brainverse XP total and adds coin rewards to the existing coin balance; it does not replace or reset lesson XP.
- This is a free, device-local prototype: no paid pass, online season, cloud sync or leaderboard is enabled.
- Company / publisher: **Play9bit Global**.


## Stage 20 — Achievements 2.0: Hall of Achievements
- Added a dedicated achievement collection with 15 milestones covering lessons, XP, perfect runs, coins, story adventures, chapter unlocks and daily challenges.
- Added two secret achievements that reveal their descriptions only after discovery: a late-night lesson and a comeback after a three-day learning gap.
- Achievement coin bonuses are claimed in one batch and recorded before payout so the same reward cannot be claimed twice on the same browser/device.
- Added explorer ranks and collection progress; the existing XP, lesson and coin systems remain the source of truth.
- Achievement records and rewards are device-local and are not yet synced to cloud accounts.
- Company / publisher: **Play9bit Global**.


## Stage 21 — Avatar Customization Studio
- Added a mobile-friendly explorer studio with accessories, profile frames and colour themes.
- Added a preview that uses the learner's existing avatar choice, plus equipped cosmetic details.
- Added a coin shop: cosmetics can be bought once, then equipped or switched without paying again.
- Purchases, owned items and equipped cosmetics are stored locally; the existing avatar and coin systems are reused.
- Cosmetic inventory is device-local and is not yet cloud-synced. No real-money purchases are included.
- Company / publisher: **Play9bit Global**.


## Native Android app (Kotlin)

The native Android project is being built alongside the original web prototype. The first Android foundation is now in place:
- Kotlin + Jetpack Compose app entry point and a mobile-first dark Brainverse interface.
- Home, five learning worlds, rewards and explorer profile navigation.
- A starter interactive mission with local XP, coin and completed-lesson persistence.
- Android Gradle configuration (JDK 17, Android Gradle Plugin 8.7.3, Kotlin 2.0.21).
- GitHub Actions workflow: **Actions → Android APK → Run workflow** builds a debug APK and uploads it as the `brainverse-debug-apk` artifact.

**Build status:** Native foundation only; the existing web app's full curriculum, stories, creator/community tools, cloud account and customization systems have not yet all been ported. A successful APK build and device test are still required before calling the Android app release-ready. Debug APK is for testing, not Google Play release signing.

**Publisher:** Play9bit Global.
