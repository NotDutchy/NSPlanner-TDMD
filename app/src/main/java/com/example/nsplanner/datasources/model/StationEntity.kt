package com.example.nsplanner.datasources.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class StationEntity(
    @PrimaryKey val id: String,
    @ColumnInfo(name = "station_name") val name: String,
    @ColumnInfo(name = "station_lat") val lat: Double,
    @ColumnInfo(name = "station_long") val long: Double
)