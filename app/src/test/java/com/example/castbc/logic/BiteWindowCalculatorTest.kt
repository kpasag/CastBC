package com.example.castbc.logic

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class BiteWindowCalculatorTest {

    @Test
    fun windows_areOneHourEitherSideOfSunriseAndSunset() {
        val windows = BiteWindowCalculator.windowsFor("2026-12-03T07:50", "2026-12-03T16:15")
        assertEquals(listOf(BiteWindow("Dawn", "06:50", "08:50"), BiteWindow("Dusk", "15:15", "17:15")), windows)
    }

    @Test
    fun windows_stayInsideTheDay() {
        val windows = BiteWindowCalculator.windowsFor("2026-06-21T00:30", "2026-06-21T23:30")
        assertEquals("00:00", windows[0].start)
        assertEquals("23:59", windows[1].end)
    }

    @Test
    fun badInput_returnsNoWindows() {
        assertTrue(BiteWindowCalculator.windowsFor("not a time", "2026-12-03T16:15").isEmpty())
        assertNull(BiteWindowCalculator.toMinutes("2026-12-03"))
    }
}
