package com.example.castbc.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface SpotDao {
    @Insert
    suspend fun insert(spot: Spot)

    @Query("SELECT * FROM spots")
    suspend fun getAll(): List<Spot>

    @Insert
    suspend fun insertAll(spots: List<Spot>)

    @Query("SELECT * FROM spots WHERE id = :id")
    suspend fun getById(id: Int): Spot?

    @Query("SELECT COUNT(*) FROM spots")
    suspend fun count(): Int

    @Update
    suspend fun update(spot: Spot)
}
