package com.example.castbc.logic

import com.example.castbc.data.Spot
import com.example.castbc.data.WaterBodyType
import com.example.castbc.data.WaterType
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SpotFilterTest {
    private fun spot(waterType: WaterType, isStocked: Boolean = false, isFavourite: Boolean = false) = Spot(
        name = "Test",
        waterBodyType = WaterBodyType.LAKE,
        waterType = waterType,
        commonSpecies = "",
        bestSeasons = "",
        bestTimeOfDay = "",
        isStocked = isStocked,
        tips = "",
        isFavourite = isFavourite
    )

    @Test
    fun noFilters_matchesEverything() {
        WaterType.entries.forEach { assertTrue(SpotFilter.matches(spot(it), emptySet())) }
    }

    @Test
    fun freshFilter_includesBoundaryButNotTidal() {
        val filters = setOf(SpotFilter.FRESH)
        assertTrue(SpotFilter.matches(spot(WaterType.FRESH), filters))
        assertTrue(SpotFilter.matches(spot(WaterType.BOUNDARY), filters))
        assertFalse(SpotFilter.matches(spot(WaterType.TIDAL), filters))
    }

    @Test
    fun stockedAndFavourites_mustBothMatch() {
        val filters = setOf(SpotFilter.STOCKED, SpotFilter.FAVOURITES)
        assertTrue(SpotFilter.matches(spot(WaterType.FRESH, isStocked = true, isFavourite = true), filters))
        assertFalse(SpotFilter.matches(spot(WaterType.FRESH, isStocked = true), filters))
    }
}
