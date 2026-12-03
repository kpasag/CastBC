package com.example.castbc.data

data class Spot(
    val id: Int,
    val name: String,
    val waterBodyType: WaterBodyType,
    val waterType: WaterType,
    val commonSpecies: String,
    val bestSeasons: String,
    val bestTimeOfDay: String,
    val isStocked: Boolean,
    val tips: String,
    val isFavourite: Boolean = false
)