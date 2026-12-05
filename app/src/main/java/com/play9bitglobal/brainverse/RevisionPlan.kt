package com.play9bitglobal.brainverse

/**
 * A deterministic spaced-revision queue stored locally on the device.
 * dueDayKeys contains local day keys for 1, 3, 7, 14 and 30 days ahead.
 */
data class RevisionEntry(
    val lessonId: String,
    val dueDayKey: Int,
    val intervalDays: Int,
    val successfulReviews: Int
)

data class RevisionPlan(val entries: Map<String, RevisionEntry> = emptyMap()) {
    fun dueEntries(todayKey: Int): List<RevisionEntry> =
        entries.values.filter { it.dueDayKey <= todayKey }.sortedBy { it.dueDayKey }

    fun recordAnswer(lessonId: String, isCorrect: Boolean, dueDayKeys: List<Int>): RevisionPlan {
        val id = lessonId.trim()
        if (id.isEmpty() || dueDayKeys.size < 5 || dueDayKeys.take(5).any { it <= 0 }) return this
        val existing = entries[id]
        if (!isCorrect) {
            return copy(entries = entries + (id to RevisionEntry(id, dueDayKeys[0], 1, 0)))
        }
        if (existing == null) return this
        val nextSuccess = existing.successfulReviews + 1
        if (nextSuccess >= 5) return copy(entries = entries - id)
        val intervals = listOf(1, 3, 7, 14, 30)
        val updated = RevisionEntry(id, dueDayKeys[nextSuccess], intervals[nextSuccess], nextSuccess)
        return copy(entries = entries + (id to updated))
    }

    fun toStoredValues(): Set<String> = entries.values.map {
        "${it.lessonId}|${it.dueDayKey}|${it.intervalDays}|${it.successfulReviews}"
    }.toSet()

    companion object {
        fun fromStoredValues(values: Set<String>): RevisionPlan {
            val parsed = values.mapNotNull { value ->
                val parts = value.split('|')
                if (parts.size != 4) return@mapNotNull null
                val id = parts[0].trim()
                val due = parts[1].toIntOrNull() ?: return@mapNotNull null
                val interval = parts[2].toIntOrNull() ?: return@mapNotNull null
                val successes = parts[3].toIntOrNull() ?: return@mapNotNull null
                if (id.isEmpty() || due <= 0 || interval !in listOf(1, 3, 7, 14, 30) || successes !in 0..4) return@mapNotNull null
                RevisionEntry(id, due, interval, successes)
            }.associateBy { it.lessonId }
            return RevisionPlan(parsed)
        }
    }
}
