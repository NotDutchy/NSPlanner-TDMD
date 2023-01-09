package com.example.nsplanner.datasources.database

import androidx.room.*
import com.example.nsplanner.datasources.model.StationEntity

@Dao
interface StationDao {
    @Query("SELECT * FROM stationentity")
    fun getAll(): List<StationEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insert(station: StationEntity)

    @Delete
    fun delete(station: StationEntity)
}