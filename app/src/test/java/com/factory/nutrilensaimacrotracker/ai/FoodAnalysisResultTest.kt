package com.factory.nutrilensaimacrotracker.ai

import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Test

class FoodAnalysisResultTest {

    private val base = FoodAnalysisResult(
        foodName = "Rice",
        servingSize = "1 cup",
        calories = 200f,
        protein = 4f,
        carbs = 44f,
        fat = 1f,
        fiber = 2f,
        sugar = 0.5f
    )

    @Test
    fun `scaled by 2 doubles calories and macros`() {
        val r = base.scaled(2f)
        assertEquals(400f, r.calories, 0.001f)
        assertEquals(8f, r.protein, 0.001f)
        assertEquals(88f, r.carbs, 0.001f)
        assertEquals(2f, r.fat, 0.001f)
        assertEquals(4f, r.fiber, 0.001f)
        assertEquals(1f, r.sugar, 0.001f)
        assertEquals("1 cup (x2)", r.servingSize)
        assertEquals("Rice", r.foodName)
    }

    @Test
    fun `scaled by fractional factor uses decimal label`() {
        val r = base.scaled(0.75f)
        assertEquals(150f, r.calories, 0.001f)
        assertEquals(33f, r.carbs, 0.001f)
        assertEquals("1 cup (x0.75)", r.servingSize)
        assertEquals("1 cup (x1.5)", base.scaled(1.5f).servingSize)
    }

    @Test
    fun `scaled by 1 returns unchanged result`() {
        assertSame(base, base.scaled(1f))
    }
}
