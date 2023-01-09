package com.example.nsplanner.datasources.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.nsplanner.datasources.model.StationEntity

@Database(entities = [StationEntity::class], version = 1)
abstract class AppDatabase :RoomDatabase() {
    abstract fun stationDao(): StationDao
}
