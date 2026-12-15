package com.factory.nutrilensaimacrotracker.data.model

import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate

class StreakTest {

    private val today = LocalDate.of(2026, 12, 15)

    private fun daysAgo(vararg n: Long) = n.map { today.minusDays(it) }

    @Test
    fun `empty list returns 0`() = assertEquals(0, computeStreak(emptyList(), today))

    @Test
    fun `today only returns 1`() = assertEquals(1, computeStreak(daysAgo(0), today))

    @Test
    fun `today plus two previous days returns 3`() =
        assertEquals(3, computeStreak(daysAgo(0, 1, 2), today))

    @Test
    fun `yesterday and day before without today returns 2`() =
        assertEquals(2, computeStreak(daysAgo(1, 2), today))

    @Test
    fun `one day gap resets the count`() =
        assertEquals(2, computeStreak(daysAgo(0, 1, 3, 4, 5), today))

    @Test
    fun `last log two days ago returns 0`() =
        assertEquals(0, computeStreak(daysAgo(2, 3), today))

    @Test
    fun `crosses month boundary`() {
        val jan2 = LocalDate.of(2027, 1, 2)
        val dates = listOf(jan2, LocalDate.of(2027, 1, 1), LocalDate.of(2026, 12, 31))
        assertEquals(3, computeStreak(dates, jan2))
    }
}
