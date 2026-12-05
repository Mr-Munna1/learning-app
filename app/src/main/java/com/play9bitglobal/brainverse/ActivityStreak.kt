package com.play9bitglobal.brainverse

/**
 * Local-day learning streak. Day keys are generated from the device's local
 * calendar, so year boundaries and daylight-saving changes are handled safely.
 */
data class ActivityStreak(
    val lastActiveDayKey: Int = 0,
    val currentStreak: Int = 0,
    val bestStreak: Int = 0
) {
    fun recordActivity(todayKey: Int, yesterdayKey: Int): ActivityStreak {
        if (todayKey <= 0 || yesterdayKey <= 0 || todayKey < lastActiveDayKey) return this
        if (todayKey == lastActiveDayKey) return this

        val nextCurrent = if (lastActiveDayKey == yesterdayKey) currentStreak + 1 else 1
        return ActivityStreak(
            lastActiveDayKey = todayKey,
            currentStreak = nextCurrent,
            bestStreak = maxOf(bestStreak, nextCurrent)
        )
    }
}
