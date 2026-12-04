package com.example.castbc.logic

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

class CatchValidatorTest {

    @Test
    fun validCatch_returnsNoError() {
        assertNull(CatchValidator.validate("Rainbow Trout", 1, "35.5", "1.2"))
    }

    @Test
    fun blankWeight_isAllowed() {
        assertNull(CatchValidator.validate("Rainbow Trout", 1, "35.5", ""))
    }

    @Test
    fun blankSpecies_isRejected() {
        assertEquals("Choose a species", CatchValidator.validate(" ", 1, "35.5", ""))
    }

    @Test
    fun missingSpot_isRejected() {
        assertEquals("Choose a spot", CatchValidator.validate("Rainbow Trout", 0, "35.5", ""))
    }

    @Test
    fun nonNumericLength_isRejected() {
        assertEquals("Enter the length as a number", CatchValidator.validate("Rainbow Trout", 1, "abc", ""))
    }

    @Test
    fun zeroAndNegativeLengths_areRejected() {
        assertNotNull(CatchValidator.validate("Rainbow Trout", 1, "0", ""))
        assertNotNull(CatchValidator.validate("Rainbow Trout", 1, "-5", ""))
    }

    @Test
    fun impossibleLength_isRejected() {
        assertNotNull(CatchValidator.validate("White Sturgeon", 1, "601", ""))
    }

    @Test
    fun impossibleOrBadWeight_isRejected() {
        assertNotNull(CatchValidator.validate("Rainbow Trout", 1, "35", "-1"))
        assertNotNull(CatchValidator.validate("Rainbow Trout", 1, "35", "701"))
        assertEquals("Enter the weight as a number", CatchValidator.validate("Rainbow Trout", 1, "35", "heavy"))
    }
}
