package com.factory.nutrilensaimacrotracker.ui.components

import org.junit.Assert.assertEquals
import org.junit.Test

class ProgressDescriptionTest {

    @Test
    fun `under goal describes calories left and uses minus`() {
        assertEquals(
            "Today's calories: 1200 of 2000 calories eaten, 800 left",
            calorieSummaryDescription(1200f, 2000f)
        )
        assertEquals("-", calorieOperatorSymbol(1200f, 2000f))
    }

    @Test
    fun `exactly at goal shows zero left`() {
        assertEquals(
            "Today's calories: 2000 of 2000 calories eaten, 0 left",
            calorieSummaryDescription(2000f, 2000f)
        )
        assertEquals("-", calorieOperatorSymbol(2000f, 2000f))
    }

    @Test
    fun `over goal describes calories over and uses plus`() {
        assertEquals(
            "Today's calories: 2150 of 2000 calories eaten, 150 over",
            calorieSummaryDescription(2150f, 2000f)
        )
        assertEquals("+", calorieOperatorSymbol(2150f, 2000f))
    }

    @Test
    fun `macro description includes label current and target`() {
        assertEquals("Protein 80 of 150 grams", macroProgressDescription("Protein", 80.4f, 150f))
    }
}
