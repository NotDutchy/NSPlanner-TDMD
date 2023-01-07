package nl.avans.nsplanner.data.datasources.location

import android.annotation.SuppressLint
import android.content.Context
import android.location.Location
import com.google.android.gms.location.CurrentLocationRequest
import com.google.android.gms.location.LocationListener
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationServices
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.catch
import kotlin.coroutines.resume
import kotlin.coroutines.suspendCoroutine

class FusedLocationDataSource(
    context: Context
) {
    private val fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(context)

    /*
    private val geofencingClient = LocationServices.getGeofencingClient(context)

    @SuppressLint("MissingPermission")
    suspend fun registerGeofences(
        request: GeofencingRequest,
        pending: PendingIntent,
    ): Result<Unit> = suspendCoroutine { continuation ->
        geofencingClient.addGeofences(request, pending).run {
            addOnSuccessListener {
                // Geofences added
                continuation.resume(Result.success(Unit))
            }
            addOnFailureListener {
                // Failed to add geofences
                continuation.resume(Result.failure(it))
            }
        }
    }
    */

    @SuppressLint("MissingPermission")
    suspend fun getLastLocation(): Result<Location> = suspendCoroutine { continuation ->
        fusedLocationProviderClient.lastLocation
            .addOnSuccessListener {
                // Note: it is of type Location! a platform type that can be null
                if (it !== null) {
                    continuation.resume(Result.success(it))
                } else {
                    continuation.resume(Result.failure(Exception("No location available")))
                }
            }
            .addOnFailureListener {
                continuation.resume(Result.failure(it))
            }
    }

    @SuppressLint("MissingPermission")
    suspend fun getCurrentLocation(
        request: CurrentLocationRequest,
    ): Result<Location> = suspendCoroutine { continuation ->
        fusedLocationProviderClient.getCurrentLocation(
            request,
            null
        )
            .addOnSuccessListener {
                // Note: it is of type Location! a platform type that can be null
                if (it !== null) {
                    continuation.resume(Result.success(it))
                } else {
                    continuation.resume(Result.failure(Exception("No location available")))
                }
            }
            .addOnFailureListener {
                continuation.resume(Result.failure(it))
            }
    }

    @SuppressLint("MissingPermission")
    fun trackCurrentLocation(
        request: LocationRequest,
    ): Flow<Result<Location>> = callbackFlow {
        val listener = LocationListener { location -> trySend(Result.success(location)) }

        fusedLocationProviderClient.requestLocationUpdates(request, listener, null)

        awaitClose {
            fusedLocationProviderClient.removeLocationUpdates(listener)
        }
    }.catch {
        emit(Result.failure(it))
    }

}