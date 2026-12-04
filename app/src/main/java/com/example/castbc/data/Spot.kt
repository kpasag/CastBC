package com.example.castbc.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "spots")
data class Spot(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val waterBodyType: WaterBodyType,
    val waterType: WaterType,
    val commonSpecies: String,
    val bestSeasons: String,
    val bestTimeOfDay: String,
    val isStocked: Boolean,
    val tips: String,
    val isFavourite: Boolean = false,
    val gazettedName: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val boundaryNote: String = "",
    val tideStationCode: String = "",
    val officialLink: String = ""
)