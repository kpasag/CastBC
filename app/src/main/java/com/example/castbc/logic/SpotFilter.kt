package com.example.castbc.logic

import com.example.castbc.data.Spot
import com.example.castbc.data.WaterType

enum class SpotFilter(val label: String) {
    FRESH("Fresh"),
    TIDAL("Tidal"),
    STOCKED("Stocked"),
    FAVOURITES("Favourites");

    companion object {
        fun matches(spot: Spot, filters: Set<SpotFilter>): Boolean {
            val wantsFresh = FRESH in filters
            val wantsTidal = TIDAL in filters
            val matchesWater = when {
                wantsFresh && !wantsTidal -> spot.waterType != WaterType.TIDAL
                wantsTidal && !wantsFresh -> spot.waterType != WaterType.FRESH
                else -> true
            }
            val matchesStocked = STOCKED !in filters || spot.isStocked
            val matchesFavourite = FAVOURITES !in filters || spot.isFavourite
            return matchesWater && matchesStocked && matchesFavourite
        }
    }
}
