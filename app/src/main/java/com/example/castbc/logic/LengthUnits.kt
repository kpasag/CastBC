package com.example.castbc.logic

import java.util.Locale

object LengthUnits {
    const val CM = "cm"
    const val INCHES = "in"
    const val CM_PER_INCH = 2.54

    fun toCm(value: Double, unit: String): Double {
        return if (unit == INCHES) value * CM_PER_INCH else value
    }

    fun fromCm(cm: Double, unit: String): Double {
        return if (unit == INCHES) cm / CM_PER_INCH else cm
    }

    fun formatNumber(cm: Double, unit: String): String {
        return String.format(Locale.US, "%.1f", fromCm(cm, unit))
    }

    fun format(cm: Double, unit: String): String {
        return "${formatNumber(cm, unit)} $unit"
    }
}
