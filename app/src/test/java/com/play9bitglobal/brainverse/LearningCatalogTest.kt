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
