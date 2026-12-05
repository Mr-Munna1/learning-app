# BRAINVERSE — Master Product Roadmap

**Product promise:** Learn. Create. Compete. Become.  
**Publisher:** Play9bit Global  
**Platform:** Android first (Kotlin + Jetpack Compose), designed for a future tablet/web expansion.

This is the delivery plan, not a claim that every item already exists. Each stage has a demoable outcome and a quality gate. A stage is not marked complete until its code is merged, CI is green, and the user-facing flow has been checked.

## Product quality target (9.5/10)

- **Learning quality:** accurate, age-appropriate, structured from beginner to advanced, examples before tests, explanations after answers.
- **Experience:** polished, accessible, responsive on small Android phones, clear empty/loading/error states, no dead buttons.
- **Reliability:** automated build and tests, safe migrations, crash-free navigation, progress survives app restarts.
- **Trust:** transparent AI limitations, privacy controls, safe community design, no fake certificates or unsupported claims.
- **Performance:** offline-first core lessons, small APK where practical, lazy loading, low-memory device support.
- **Security:** no secrets in app code, encrypted transport, safe code execution isolated from the Android app, moderation and abuse controls.

## Current implementation snapshot

### Implemented in the repository
- Kotlin Android app shell and Jetpack Compose dark theme.
- Five bottom tabs: Home, Learn, Code, Arena, Profile.
- Learning Hub search plus selectable world filters, with live counts for matching paths and lessons.
- Nine learning paths across six worlds: Science Foundations, Biology Foundations, Physics Foundations, Chemistry Foundations, Geography, English, Maths, Programming Fundamentals and General Knowledge.
- Three short lessons per path (27 lessons total), each with concept text, key takeaways and two multiple-choice checks.
- First hands-on lesson activity: an interactive photosynthesis model with adjustable sunlight and water, a live limiting-factor indicator and an explicit simulation disclaimer.
- Second hands-on activity: a physics speed model with adjustable distance and time, live average-speed calculation and constant-speed assumption note.
- Third hands-on activity: a fraction model with adjustable numerator and denominator, live shaded proportion and percentage feedback.
- Fourth hands-on activity: a simplified interactive world-region map with five location missions, immediate feedback, score tracking and a replay option. It is explicitly not a navigational map.
- Fifth hands-on activity: a temperature-controlled particle-state concept model for solids, liquids and gases, with clear assumptions and material/pressure caveat.
- Expanded science starter coverage: cells, photosynthesis, ecosystems, motion, forces, energy transfer, atoms, mixtures and chemical reactions.
- Correct-answer feedback, explanation, retry, lesson completion.
- +20 XP for a newly completed lesson.
- Local level progression: level 1 starts at 0 XP, each level requires 100 XP; Profile shows current-level progress and XP remaining.
- Local learning streaks: a newly completed lesson records one active day, consecutive local calendar days extend the streak, missed days restart the current streak, and the best streak is retained. Home and Profile show current streak; Profile also shows best streak.
- Local smart-revision queue: wrong quiz answers schedule a lesson for the next day; successful revision extends the interval to 3, 7, 14 and 30 days, then clears the item after five successful reviews. The queue persists locally and Home opens a due/upcoming revision screen.
- Completed lesson IDs and XP saved locally with SharedPreferences.
- GitHub Actions workflow builds a debug APK, runs JVM tests, caches Gradle dependencies and publishes a release asset after a successful build.

### Known gaps — do not call these complete yet
- Course catalogue is a small starter sample, not a complete school/college/professional curriculum.
- Lesson content and quiz bank need expert review, more examples, diagrams, difficulty levels and much larger coverage.
- Progress is local to one installation; there is no account, cloud sync, backup or cross-device sync.
- No streak calendar/history view, per-topic mastery score or adaptive difficulty/recommendations. Revision is currently lesson-level and local to this device.
- Home world tiles still open the general learning hub rather than preselecting their matching world; learner personalization remains to be connected.
- Code Studio, Arena and Profile are still foundation/placeholder experiences; no production editor, execution service, competitions or full learner passport yet.
- No onboarding, learner age/grade/goal setup, accessibility audit, analytics/consent controls, crash reporting or settings screen.
- Automated JVM unit tests cover catalogue integrity, quiz answer bounds and exactly-once XP rules. Compose UI tests, device compatibility matrix and on-device restart verification are still pending.
- Current APK workflow produces a debug/testing APK only; signing, Play release tracks, privacy disclosures and store readiness are later work.
- Latest code changes must be verified by the matching GitHub Actions run; a pushed commit is not proof of a successful build.

## Stage-by-stage delivery

### Stage 0 — Engineering foundation
**Build:** project structure, theme tokens, app navigation, dependency/version discipline, CI, error handling and test scaffolding.  
**Experience:** app opens reliably on supported Android versions; navigation has no dead ends.  
**Quality gate:** clean GitHub Actions build, unit-test task, debug APK artifact, install/launch smoke test.

### Stage 1 — Learning experience foundation
**Build:** six worlds, reusable course/lesson/quiz models, lesson player, immutable progress rules, local completion and XP.  
**Experience:** learner can find a path, read a lesson, answer checks, retry and see saved progress.  
**Automated checks:** catalogue integrity, unique IDs, valid quiz answer keys, exactly four choices, nonblank explanations, exactly-once XP awards and cumulative XP.  
**Still required before Stage 1 sign-off:** install/launch and force-close/reopen verification on an Android device; verify saved progress survives restart and no duplicate XP is awarded through repeated navigation.

### Stage 2 — Complete learning platform
**Build:** interactive lesson activities and virtual experiments (starting with the photosynthesis model), expanded subject catalogue; school grades and skill tracks; topic/lesson prerequisites; difficulty levels; examples, diagrams, glossary, notes, bookmarks, downloadable lesson packs; question bank; practice, timed tests and exam mode. Add robust answer scoring and review of incorrect answers.  
**Experience:** learners change variables, observe outcomes, explain what happened and then apply the idea in practice.  
**Quality gate:** every simulation has scientifically reviewed rules, clear assumptions and tests for its state transitions; curriculum coverage matrix, content review checklist, offline tests, accessibility and navigation tests.

<!-- Original Stage 2 details retained in the stage definition below for scope tracking -->
**Build (remaining catalogue and study tools):** expanded subject catalogue; school grades and skill tracks; topic/lesson prerequisites; difficulty levels; examples, diagrams, glossary, notes, bookmarks, downloadable lesson packs; question bank; practice, timed tests and exam mode. Add robust answer scoring and review of incorrect answers.  
**Experience:** learner can choose age/grade/goal, follow a curriculum map, resume where they left off, revise weak topics and study offline.  
**Quality gate:** curriculum coverage matrix, content review checklist, offline tests, accessibility and navigation tests.

### Stage 3 — Learner intelligence and progress
**Build:** mastery model per topic, streak calendar, XP/levels/badges, lesson-level spaced-revision scheduler (starter version implemented), weak-topic detector, adaptive difficulty and next-best-lesson recommendations.  
**Experience:** dashboard explains what was learned, what needs revision and why the next lesson is recommended.  
**Quality gate:** deterministic recommendation tests; no misleading mastery claims; progress export/restore.

### Stage 4 — Code Studio foundations
**Build:** language tracks (Python, HTML, CSS, JavaScript, C, C++, Java, Kotlin, SQL, Dart, Go, Rust); editor surface; tabs/files; syntax highlighting; templates; autosave; input/output panel.  
**Experience:** create, edit and save small projects on a phone with readable mobile controls.  
**Quality gate:** editor stress tests, autosave/recovery, file import/export, accessibility and performance checks.

### Stage 5 — Safe coding execution and project builder
**Build:** Python runtime integration where supported; remote isolated execution for compiled/server languages; time/memory/network limits; compiler diagnostics; debugger concepts; project templates for websites, apps, games and databases; GitHub import/export.  
**Experience:** run code, inspect output, understand errors and build guided projects.  
**Quality gate:** sandbox threat model and penetration tests; execution quotas; no arbitrary code running with app privileges.

### Stage 6 — AI Professor Network
**Build:** subject-specific tutor orchestration, context-aware explanations, Socratic hints, voice input/output, whiteboard/diagram support, document tutor, citations for sourced answers, AI usage and privacy controls.  
**Experience:** ask doubts, request simpler explanations, get hints before answers and practise teach-back.  
**Quality gate:** factual evaluation sets, hallucination handling, age-appropriate safety, consent and cost controls. AI must not pretend to be a human teacher.

### Stage 7 — Virtual labs and creator tools
**Build:** physics and maths visualisations, safe virtual chemistry, biology and geography simulations; diagram maker; flashcards; notes; lesson/quiz creator; educator review tools.  
**Experience:** experiment safely, create study resources and publish moderated learning material.  
**Quality gate:** scientific accuracy review, clear simulation-vs-real-world labels, creator moderation and accessibility.

### Stage 8 — Projects, career and portfolio
**Build:** project milestones, rubrics, AI code review, career roadmaps, mock interviews, resume/portfolio builder, skill passport and transparent completion records.  
**Experience:** learner demonstrates skills through real work, not just XP.  
**Quality gate:** assessment rubrics, evidence-backed achievements, no claim of accredited certification unless formally accredited.

### Stage 9 — Brain Arena and safe community
**Build:** daily challenges, fair leaderboards, team competitions, pair programming, moderated discussions, reporting/blocking, anti-cheat and child-safety controls.  
**Experience:** compete and collaborate without harassment or unfair pay-to-win advantages.  
**Quality gate:** moderation operations, privacy-by-default, anti-cheat tests, abuse reporting and safety review before public launch.

### Stage 10 — Sync, release and scale
**Build:** optional accounts, encrypted cloud sync, backup/restore, settings, notification controls, analytics consent, crash monitoring, Play billing only if needed, signed release pipeline, staged rollout and support workflow.  
**Experience:** reliable multi-device learning with transparent privacy and support.  
**Quality gate:** security/privacy review, data deletion/export flow, signed AAB, store listing and policy compliance, staged rollout and rollback plan.

## Delivery rules

1. Build one stage at a time; do not start a feature that makes the current build unstable.
2. Keep working features working. Prefer small, reviewable commits.
3. After every stage: inspect changed files, run CI, inspect logs on failure, fix and rerun.
4. Never report success until the latest commit's workflow is green and the artifact is verified.
5. Distinguish **implemented**, **in progress**, **planned** and **not supported** in all progress updates.
6. No dead controls, fake AI, fake cloud sync, fake certificates or placeholder screens described as finished features.
7. Prioritise Android phone usability first, then tablet and other platforms.
