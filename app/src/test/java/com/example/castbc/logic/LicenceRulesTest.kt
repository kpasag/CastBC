package com.example.castbc.logic

import com.example.castbc.data.WaterType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class LicenceRulesTest {

    @Test
    fun freshWater_needsOnlyFreshwaterLicence() {
        assertEquals(listOf(LicenceRules.FRESHWATER_LICENCE), LicenceRules.licencesFor(WaterType.FRESH))
    }

    @Test
    fun tidalWater_needsOnlyTidalLicence() {
        assertEquals(listOf(LicenceRules.TIDAL_LICENCE), LicenceRules.licencesFor(WaterType.TIDAL))
    }

    @Test
    fun boundaryWater_needsBothLicences() {
        val licences = LicenceRules.licencesFor(WaterType.BOUNDARY)
        assertEquals(2, licences.size)
        assertTrue(licences.contains(LicenceRules.FRESHWATER_LICENCE))
        assertTrue(licences.contains(LicenceRules.TIDAL_LICENCE))
    }

    @Test
    fun everyWaterType_needsAtLeastOneLicence() {
        WaterType.entries.forEach { waterType ->
            assertTrue("$waterType returned no licence", LicenceRules.licencesFor(waterType).isNotEmpty())
        }
    }

    @Test
    fun tidalWater_neverReturnsFreshwaterLicence() {
        assertTrue(LicenceRules.FRESHWATER_LICENCE !in LicenceRules.licencesFor(WaterType.TIDAL))
    }
}
