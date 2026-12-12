package com.factory.nutrilensaimacrotracker.ai

data class FoodAnalysisResult(
    val foodName: String,
    val servingSize: String,
    val calories: Float,
    val protein: Float,
    val carbs: Float,
    val fat: Float,
    val fiber: Float = 0f,
    val sugar: Float = 0f,
    val notes: String = "",
    val confidence: Float = 0.9f
) {
    /** Returns a copy with calories and macros multiplied by [factor]; serving text gets " (xN)" appended. */
    fun scaled(factor: Float): FoodAnalysisResult {
        if (factor == 1f) return this
        val label = if (factor % 1f == 0f) factor.toInt().toString() else factor.toString()
        return copy(
            servingSize = "$servingSize (x$label)",
            calories = calories * factor,
            protein = protein * factor,
            carbs = carbs * factor,
            fat = fat * factor,
            fiber = fiber * factor,
            sugar = sugar * factor
        )
    }
}

sealed class AnalysisState {
    data object Idle : AnalysisState()
    data object Loading : AnalysisState()
    data class Success(val result: FoodAnalysisResult) : AnalysisState()
    data class Error(val message: String) : AnalysisState()
}
