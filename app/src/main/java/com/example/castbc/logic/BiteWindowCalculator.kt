package com.example.castbc.logic

import java.util.Locale

data class BiteWindow(val label: String, val start: String, val end: String)

object BiteWindowCalculator {
    const val WINDOW_MINUTES = 60
    private const val MINUTES_PER_HOUR = 60
    private const val MINUTES_PER_DAY = 24 * MINUTES_PER_HOUR

    fun windowsFor(sunriseIso: String, sunsetIso: String): List<BiteWindow> {
        val sunrise = toMinutes(sunriseIso) ?: return emptyList()
        val sunset = toMinutes(sunsetIso) ?: return emptyList()
        return listOf(windowAround("Dawn", sunrise), windowAround("Dusk", sunset))
    }

    fun toMinutes(isoDateTime: String): Int? {
        val parts = isoDateTime.substringAfter("T").split(":")
        if (parts.size < 2) {
            return null
        }
        val hours = parts[0].toIntOrNull() ?: return null
        val minutes = parts[1].toIntOrNull() ?: return null
        return hours * MINUTES_PER_HOUR + minutes
    }

    fun formatMinutes(totalMinutes: Int): String {
        val clamped = totalMinutes.coerceIn(0, MINUTES_PER_DAY - 1)
        return String.format(Locale.US, "%02d:%02d", clamped / MINUTES_PER_HOUR, clamped % MINUTES_PER_HOUR)
    }

    private fun windowAround(label: String, centreMinutes: Int): BiteWindow {
        return BiteWindow(
            label = label,
            start = formatMinutes(centreMinutes - WINDOW_MINUTES),
            end = formatMinutes(centreMinutes + WINDOW_MINUTES)
        )
    }
}
