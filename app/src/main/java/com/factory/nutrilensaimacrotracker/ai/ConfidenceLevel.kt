package com.factory.nutrilensaimacrotracker.ai

/** Rough guidance on how sure the AI is about an estimate. Not a measure of accuracy. */
enum class ConfidenceLevel(val label: String) {
    HIGH("High"),
    MEDIUM("Medium"),
    LOW("Low");

    companion object {
        const val HIGH_THRESHOLD = 0.8f
        const val MEDIUM_THRESHOLD = 0.6f

        fun from(confidence: Float): ConfidenceLevel = when {
            confidence >= HIGH_THRESHOLD -> HIGH
            confidence >= MEDIUM_THRESHOLD -> MEDIUM
            else -> LOW
        }
    }
}
