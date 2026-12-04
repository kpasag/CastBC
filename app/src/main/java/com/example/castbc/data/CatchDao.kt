package com.example.castbc.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface CatchDao {
    @Insert
    suspend fun insert(catchLog: CatchLog)

    @Query("SELECT * FROM catches " +
            "ORDER BY caughtAtMillis DESC")
    suspend fun getAll(): List<CatchLog>

    @Query("SELECT * FROM catches WHERE id = :id")
    suspend fun getById(id: Int): CatchLog?

    @Update
    suspend fun update(catchLog: CatchLog)

    @Delete
    suspend fun delete(catchLog: CatchLog)
}
