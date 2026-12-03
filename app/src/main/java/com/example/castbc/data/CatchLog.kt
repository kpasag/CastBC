package com.example.castbc.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "catches")
data class CatchLog (
    @PrimaryKey(autoGenerate = true) val id : Int = 0,
    val spotId: Int,
    val species: String,
    val lengthCm: Double,
    val weightKg: Double,
    val caughtAtMillis: Long,
    val method: String,
    val wasReleased: Boolean,
    val notes: String
)