package com.factory.nutrilensaimacrotracker.data.model

import java.time.LocalDate

/**
 * Number of consecutive logged days ending today, or ending yesterday when nothing
 * has been logged today yet (so the streak doesn't read 0 before the first meal).
 */
fun computeStreak(loggedDates: List<LocalDate>, today: LocalDate): Int {
    val dates = loggedDates.toHashSet()
    var day = if (today in dates) today else today.minusDays(1)
    var streak = 0
    while (day in dates) {
        streak++
        day = day.minusDays(1)
    }
    return streak
}
