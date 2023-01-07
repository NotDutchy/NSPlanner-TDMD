package nl.avans.nsplanner.domain.repositories

import android.location.Location as GPSLocation
import kotlinx.coroutines.flow.Flow
import nl.avans.nsplanner.data.datasources.entities.Location

interface LocationRepository {
    suspend fun getLastLocation(): Result<Location>
    suspend fun getCurrentLocation(): Result<Location>
    fun trackCurrentLocation(): Flow<Result<Location>>
    fun trackCurrentGPSLocation(): Flow<Result<GPSLocation>>
}