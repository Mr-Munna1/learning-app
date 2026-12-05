package com.play9bitglobal.brainverse

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Assert.assertEquals
import org.junit.Test

class LearningCatalogTest {
    @Test
    fun everyCourseHasLessonsAndUniqueIds() {
        assertTrue("Course catalogue should not be empty", learningCourses.isNotEmpty())
        val courseIds = learningCourses.map { it.id }
        assertTrue("Course IDs must be unique", courseIds.distinct().size == courseIds.size)

        val lessonIds = learningCourses.flatMap { course ->
            assertFalse("Course ${course.title} must contain lessons", course.lessons.isEmpty())
            course.lessons.map { it.id }
        }
        assertTrue("Lesson IDs must be unique", lessonIds.distinct().size == lessonIds.size)
    }

    @Test
    fun completingANewLessonAddsTwentyXpExactlyOnce() {
        val initial = LearningProgress()
        val once = initial.completeLesson("sci-observe")
        val twice = once.completeLesson("sci-observe")

        assertEquals(setOf("sci-observe"), once.completedLessonIds)
        assertEquals(20, once.totalXp)
        assertEquals(once, twice)
    }

    @Test
    fun completingDifferentLessonsAccumulatesXp() {
        val progress = LearningProgress()
            .completeLesson("sci-observe")
            .completeLesson("math-place")

        assertEquals(setOf("sci-observe", "math-place"), progress.completedLessonIds)
        assertEquals(40, progress.totalXp)
    }

    @Test
    fun levelProgressAdvancesEveryHundredXp() {
        val levelOne = LearningProgress(totalXp = 80)
        assertEquals(1, levelOne.level)
        assertEquals(80, levelOne.xpIntoCurrentLevel)
        assertEquals(0.8f, levelOne.levelProgress, 0.0001f)
        assertEquals(20, levelOne.xpRemainingForNextLevel)

        val levelTwo = LearningProgress(totalXp = 100)
        assertEquals(2, levelTwo.level)
        assertEquals(0, levelTwo.xpIntoCurrentLevel)
        assertEquals(0f, levelTwo.levelProgress, 0.0001f)
        assertEquals(100, levelTwo.xpRemainingForNextLevel)
    }

    @Test
    fun negativeStoredXpDoesNotProduceInvalidLevelProgress() {
        val progress = LearningProgress(totalXp = -50)
        assertEquals(1, progress.level)
        assertEquals(0, progress.xpIntoCurrentLevel)
        assertEquals(0f, progress.levelProgress, 0.0001f)
    }

    @Test
    fun firstLessonStartsStreakAtOne() {
        val streak = ActivityStreak().recordActivity(20261205, 20261204)
        assertEquals(20261205, streak.lastActiveDayKey)
        assertEquals(1, streak.currentStreak)
        assertEquals(1, streak.bestStreak)
    }

    @Test
    fun multipleLessonsOnSameDayDoNotIncreaseStreak() {
        val first = ActivityStreak().recordActivity(20261205, 20261204)
        assertEquals(first, first.recordActivity(20261205, 20261204))
    }

    @Test
    fun activityOnNextCalendarDayIncrementsStreak() {
        val yesterday = ActivityStreak().recordActivity(20261204, 20261203)
        val today = yesterday.recordActivity(20261205, 20261204)
        assertEquals(2, today.currentStreak)
        assertEquals(2, today.bestStreak)
    }

    @Test
    fun missedDayRestartsCurrentStreakButKeepsBest() {
        val previous = ActivityStreak(20261202, 4, 4)
        val restarted = previous.recordActivity(20261205, 20261204)
        assertEquals(1, restarted.currentStreak)
        assertEquals(4, restarted.bestStreak)
    }

    @Test
    fun clockMovingBackwardsDoesNotEraseStreak() {
        val previous = ActivityStreak(20261205, 3, 3)
        assertEquals(previous, previous.recordActivity(20261204, 20261203))
    }

    @Test
    fun wrongAnswerSchedulesLessonForTomorrow() {
        val plan = RevisionPlan().recordAnswer("sci-cells", false, listOf(20261206, 20261208, 20261212, 20261219, 20270104))
        val entry = plan.entries.getValue("sci-cells")
        assertEquals(20261206, entry.dueDayKey)
        assertEquals(1, entry.intervalDays)
        assertEquals(0, entry.successfulReviews)
        assertEquals(1, plan.dueEntries(20261206).size)
    }

    @Test
    fun successfulReviewsIncreaseIntervalsAndEventuallyClearThePlan() {
        var plan = RevisionPlan().recordAnswer("sci-cells", false, listOf(20261206, 20261208, 20261212, 20261219, 20270104))
        plan = plan.recordAnswer("sci-cells", true, listOf(20261207, 20261209, 20261213, 20261220, 20270105))
        assertEquals(3, plan.entries.getValue("sci-cells").intervalDays)
        plan = plan.recordAnswer("sci-cells", true, listOf(20261210, 20261212, 20261216, 20261223, 20270108))
        assertEquals(7, plan.entries.getValue("sci-cells").intervalDays)
        plan = plan.recordAnswer("sci-cells", true, listOf(20261217, 20261219, 20261223, 20261230, 20270115))
        assertEquals(14, plan.entries.getValue("sci-cells").intervalDays)
        plan = plan.recordAnswer("sci-cells", true, listOf(20261231, 20270102, 20270106, 20270113, 20270129))
        assertEquals(30, plan.entries.getValue("sci-cells").intervalDays)
        plan = plan.recordAnswer("sci-cells", true, listOf(20270130, 20270201, 20270205, 20270212, 20270228))
        assertTrue(plan.entries.isEmpty())
    }

    @Test
    fun anotherWrongAnswerResetsTheRevisionInterval() {
        val first = RevisionPlan().recordAnswer("math-place", false, listOf(20261206, 20261208, 20261212, 20261219, 20270104))
        val advanced = first.recordAnswer("math-place", true, listOf(20261207, 20261209, 20261213, 20261220, 20270105))
        val reset = advanced.recordAnswer("math-place", false, listOf(20261210, 20261212, 20261216, 20261223, 20270108))
        assertEquals(1, reset.entries.getValue("math-place").intervalDays)
        assertEquals(0, reset.entries.getValue("math-place").successfulReviews)
    }

    @Test
    fun revisionPlanPersistsAndIgnoresMalformedEntries() {
        val original = RevisionPlan().recordAnswer("geo-earth", false, listOf(20261206, 20261208, 20261212, 20261219, 20270104))
        val restored = RevisionPlan.fromStoredValues(original.toStoredValues() + setOf("broken|data", "bad|0|999|20"))
        assertEquals(original, restored)
    }

    @Test
    fun correctAnswerWithoutExistingRevisionDoesNotCreateQueueItem() {
        val plan = RevisionPlan().recordAnswer("english-vowels", true, listOf(20261206, 20261208, 20261212, 20261219, 20270104))
        assertTrue(plan.entries.isEmpty())
    }

    @Test
    fun matterLessonIncludesInteractiveParticleStateLab() {
        val lesson = learningCourses.flatMap { it.lessons }.first { it.id == "sci-matter" }
        assertEquals(LearningActivityType.PARTICLE_STATE_SIMULATION, lesson.activity?.type)
        assertTrue(lesson.activity?.instruction?.contains("particles") == true)
    }

    @Test
    fun geographyLessonIncludesInteractiveWorldMapExplorer() {
        val lesson = learningCourses.flatMap { it.lessons }.first { it.id == "geo-continents" }
        assertEquals(LearningActivityType.WORLD_MAP_EXPLORER, lesson.activity?.type)
        assertTrue(lesson.activity?.instruction?.contains("five location missions") == true)
    }

    @Test
    fun fractionsLessonIncludesInteractiveFractionModel() {
        val lesson = learningCourses.flatMap { it.lessons }.first { it.id == "math-fractions" }
        assertEquals(LearningActivityType.FRACTION_MODEL, lesson.activity?.type)
        assertTrue(lesson.activity?.instruction?.contains("denominator") == true)
    }

    @Test
    fun motionLessonIncludesInteractiveSpeedLab() {
        val lesson = learningCourses.flatMap { it.lessons }.first { it.id == "phy-motion" }
        assertEquals(LearningActivityType.MOTION_SPEED_SIMULATION, lesson.activity?.type)
        assertTrue(lesson.activity?.instruction?.contains("distance") == true)
    }

    @Test
    fun photosynthesisLessonIncludesHandsOnSimulation() {
        val lesson = learningCourses.flatMap { it.lessons }.first { it.id == "bio-photosynthesis" }
        assertEquals(LearningActivityType.PHOTOSYNTHESIS_SIMULATION, lesson.activity?.type)
        assertTrue(lesson.activity?.instruction?.isNotBlank() == true)
    }

    @Test
    fun blankLessonIdDoesNotChangeProgress() {
        val initial = LearningProgress()
        assertEquals(initial, initial.completeLesson("  "))
    }

    @Test
    fun everyQuizHasValidAnswerAndFourChoices() {
        learningCourses.forEach { course ->
            course.lessons.forEach { lesson ->
                assertFalse("Lesson ${lesson.title} must contain questions", lesson.questions.isEmpty())
                lesson.questions.forEach { question ->
                    assertTrue("Question must have four choices", question.choices.size == 4)
                    assertTrue(
                        "Answer index must point to a valid choice in ${lesson.title}",
                        question.answer in question.choices.indices
                    )
                    assertTrue("Question text must not be blank", question.prompt.isNotBlank())
                    assertTrue("Explanation must not be blank", question.explanation.isNotBlank())
                }
            }
        }
    }
}
