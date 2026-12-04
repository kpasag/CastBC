package com.example.castbc.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [Spot::class, CatchLog::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun spotDao(): SpotDao
    abstract fun catchDao(): CatchDao
}
