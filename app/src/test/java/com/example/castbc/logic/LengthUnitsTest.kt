package com.example.castbc.logic

import org.junit.Assert.assertEquals
import org.junit.Test

class LengthUnitsTest {
    private val delta = 0.0001

    @Test
    fun inches_convertToCm() {
        assertEquals(25.4, LengthUnits.toCm(10.0, LengthUnits.INCHES), delta)
    }

    @Test
    fun cm_convertBackToInches() {
        assertEquals(10.0, LengthUnits.fromCm(25.4, LengthUnits.INCHES), delta)
    }

    @Test
    fun cm_isUnchanged() {
        assertEquals(42.0, LengthUnits.toCm(42.0, LengthUnits.CM), delta)
        assertEquals(42.0, LengthUnits.fromCm(42.0, LengthUnits.CM), delta)
    }

    @Test
    fun roundTrip_keepsTheValue() {
        val cm = 33.3
        assertEquals(cm, LengthUnits.toCm(LengthUnits.fromCm(cm, LengthUnits.INCHES), LengthUnits.INCHES), delta)
    }

    @Test
    fun format_usesOneDecimalAndUnit() {
        assertEquals("10.0 in", LengthUnits.format(25.4, LengthUnits.INCHES))
        assertEquals("35.5 cm", LengthUnits.format(35.5, LengthUnits.CM))
    }
}
