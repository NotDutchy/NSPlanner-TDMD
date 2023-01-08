package com.example.nsplanner.domain.repositories

import com.example.nsplanner.domain.entities.Location
import android.location.Location as GPSLocation
import kotlinx.coroutines.flow.Flow

interface LocationRepository {
    suspend fun getLastLocation(): Result<Location>
    suspend fun getCurrentLocation(): Result<Location>
    fun trackCurrentLocation(): Flow<Result<Location>>
    fun trackCurrentGPSLocation(): Flow<Result<GPSLocation>>
}