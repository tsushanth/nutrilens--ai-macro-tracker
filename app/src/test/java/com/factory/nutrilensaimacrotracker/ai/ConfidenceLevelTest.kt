package com.factory.nutrilensaimacrotracker.ai

import org.junit.Assert.assertEquals
import org.junit.Test

class ConfidenceLevelTest {

    @Test
    fun `high confidence at and above 0_8`() {
        assertEquals(ConfidenceLevel.HIGH, ConfidenceLevel.from(0.9f))
        assertEquals(ConfidenceLevel.HIGH, ConfidenceLevel.from(0.8f))
        assertEquals(ConfidenceLevel.HIGH, ConfidenceLevel.from(1.0f))
    }

    @Test
    fun `medium confidence from 0_6 up to 0_8`() {
        assertEquals(ConfidenceLevel.MEDIUM, ConfidenceLevel.from(0.6f))
        assertEquals(ConfidenceLevel.MEDIUM, ConfidenceLevel.from(0.79f))
    }

    @Test
    fun `low confidence below 0_6`() {
        assertEquals(ConfidenceLevel.LOW, ConfidenceLevel.from(0.5f))
        assertEquals(ConfidenceLevel.LOW, ConfidenceLevel.from(0.59f))
        assertEquals(ConfidenceLevel.LOW, ConfidenceLevel.from(0f))
    }
}
