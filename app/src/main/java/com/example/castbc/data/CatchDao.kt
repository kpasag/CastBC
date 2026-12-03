package com.example.castbc.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface CatchDao {
    @Insert
    suspend fun insert(catchLog: CatchLog)

    @Query("SELECT * FROM catches " +
            "ORDER BY caughtAtMillis DESC")
    suspend fun getAll(): List<CatchLog>

}