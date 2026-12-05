package com.play9bitglobal.brainverse

/**
 * Immutable local learning progress. Keeping completion rules pure makes XP
 * awarding deterministic and straightforward to verify with unit tests.
 */
data class LearningProgress(
    val completedLessonIds: Set<String> = emptySet(),
    val totalXp: Int = 0
) {
    fun completeLesson(lessonId: String): LearningProgress {
        val normalizedId = lessonId.trim()
        if (normalizedId.isEmpty() || normalizedId in completedLessonIds) return this

        return copy(
            completedLessonIds = completedLessonIds + normalizedId,
            totalXp = totalXp + XP_PER_LESSON
        )
    }

    companion object {
        const val XP_PER_LESSON = 20
    }
}
