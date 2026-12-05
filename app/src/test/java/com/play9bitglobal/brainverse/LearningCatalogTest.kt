package com.play9bitglobal.brainverse

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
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
