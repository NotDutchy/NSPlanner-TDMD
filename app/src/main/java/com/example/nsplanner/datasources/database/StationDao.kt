package com.example.nsplanner.datasources.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.nsplanner.datasources.model.StationEntity

@Dao
interface StationDao {
    @Query("SELECT * FROM stationentity")
    fun getAll(): List<StationEntity>

    @Insert
    fun insert(station: StationEntity)

    @Delete
    fun delete(station: StationEntity)
}