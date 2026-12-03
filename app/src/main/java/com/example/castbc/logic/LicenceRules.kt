package com.example.castbc.logic

import com.example.castbc.data.WaterType

object LicenceRules {
    const val FRESHWATER_LICENCE = "BC Freshwater Fishing Licence"
    const val TIDAL_LICENCE = "BC Tidal Waters Sport Fishing Licence"

    fun licencesFor(waterType: WaterType): List<String> = when (waterType) {
        WaterType.FRESH -> listOf(FRESHWATER_LICENCE)
        WaterType.TIDAL -> listOf(TIDAL_LICENCE)
        WaterType.BOUNDARY -> listOf(FRESHWATER_LICENCE, TIDAL_LICENCE)
    }
}
