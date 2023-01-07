package com.example.nsplanner.datasources.repos

import com.example.nsplanner.domain.entities.Location
import android.location.Location as GPSLocation
import kotlinx.coroutines.flow.Flow

interface LocationRepo {
    suspend fun getLastLocation(): Result<Location>
    suspend fun getCurrentLocation(): Result<Location>
    fun trackCurrentLocation(): Flow<Result<Location>>
    fun trackCurrentGPSLocation(): Flow<Result<GPSLocation>>
}