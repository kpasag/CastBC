package com.example.castbc.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface SpotDao {
    @Insert
    suspend fun insert(spot: Spot)

    @Query("SELECT * FROM spots")
    suspend fun getAll(): List<Spot>
}