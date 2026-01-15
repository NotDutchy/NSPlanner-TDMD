package com.example.nsplanner.datasources.location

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

class LocationDataSource (
    context: Context
) {
    private val lpc = LocationServices.getFusedLocationProviderClient(context)

    @SuppressLint("MissingPermission")
    suspend fun getLastLocation(): Result<Location> = suspendCoroutine { continuation ->
        lpc.lastLocation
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
        lpc.getCurrentLocation(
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

        lpc.requestLocationUpdates(request, listener, null)

        awaitClose {
            lpc.removeLocationUpdates(listener)
        }
    }.catch {
        emit(Result.failure(it))
    }
}