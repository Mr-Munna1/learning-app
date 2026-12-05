package com.play9bitglobal.brainverse

/**
 * Immutable local learning progress. Keeping completion rules pure makes XP
 * awarding deterministic and straightforward to verify with unit tests.
 */
data class LearningProgress(
    val completedLessonIds: Set<String> = emptySet(),
    val totalXp: Int = 0
) {
    /** Levels start at 1 and advance every 100 XP. */
    val level: Int
        get() = totalXp.coerceAtLeast(0) / XP_PER_LEVEL + 1

    /** XP earned inside the current level (0..99). */
    val xpIntoCurrentLevel: Int
        get() = totalXp.coerceAtLeast(0) % XP_PER_LEVEL

    /** Fraction used by the level progress indicator (0f..1f). */
    val levelProgress: Float
        get() = xpIntoCurrentLevel.toFloat() / XP_PER_LEVEL

    val xpRemainingForNextLevel: Int
        get() = XP_PER_LEVEL - xpIntoCurrentLevel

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
        const val XP_PER_LEVEL = 100
    }
}
