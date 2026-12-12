package com.factory.nutrilensaimacrotracker.ui.screens

import org.junit.Assert.assertEquals
import org.junit.Test

class InSampleSizeTest {

    @Test
    fun `4000x3000 targeting 1024 returns 4`() {
        assertEquals(4, calculateInSampleSize(4000, 3000, 1024))
    }

    @Test
    fun `4000x3000 at decode limit keeps longest side at least 1024`() {
        val sample = calculateInSampleSize(4000, 3000, 2048)
        assertEquals(2, sample)
        assertEquals(2000, 4000 / sample)
    }

    @Test
    fun `portrait orientation uses longest side`() {
        assertEquals(4, calculateInSampleSize(3000, 8000, 2048))
    }

    @Test
    fun `small image is not downsampled`() {
        assertEquals(1, calculateInSampleSize(800, 600, 1024))
        assertEquals(1, calculateInSampleSize(2048, 1536, 2048))
    }

    @Test
    fun `invalid bounds return 1`() {
        assertEquals(1, calculateInSampleSize(-1, -1, 1024))
        assertEquals(1, calculateInSampleSize(0, 100, 1024))
    }
}
