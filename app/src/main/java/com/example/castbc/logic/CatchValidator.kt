package com.example.castbc.logic

object CatchValidator {
    const val MAX_LENGTH_CM = 600.0
    const val MAX_WEIGHT_KG = 700.0

    fun validate(species: String, spotId: Int, lengthText: String, weightText: String): String? {
        if (species.isBlank()) {
            return "Choose a species"
        }
        if (spotId <= 0) {
            return "Choose a spot"
        }
        val length = lengthText.toDoubleOrNull() ?: return "Enter the length as a number"
        if (length <= 0.0 || length > MAX_LENGTH_CM) {
            return "Length must be more than 0 and at most $MAX_LENGTH_CM cm"
        }
        if (weightText.isBlank()) {
            return null
        }
        val weight = weightText.toDoubleOrNull() ?: return "Enter the weight as a number"
        if (weight <= 0.0 || weight > MAX_WEIGHT_KG) {
            return "Weight must be more than 0 and at most $MAX_WEIGHT_KG kg"
        }
        return null
    }
}
