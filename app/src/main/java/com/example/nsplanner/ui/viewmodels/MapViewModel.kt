package com.example.nsplanner.ui.viewmodels

import android.location.Location as GPSLocation
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nsplanner.domain.entities.Poi
import com.example.nsplanner.domain.usecases.TrackLocationUsecase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import org.osmdroid.api.IGeoPoint
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.overlay.mylocation.IMyLocationConsumer
import org.osmdroid.views.overlay.mylocation.IMyLocationProvider

class MapViewModel (
    trackLocation: TrackLocationUsecase
): ViewModel() {

    private val _isTrackingRoute = MutableStateFlow(false)
    private var _route = MutableStateFlow(listOf<GeoPoint>())
    private var _hasRoute = MutableStateFlow(false)
    private var _locationEnabled = MutableStateFlow(true)
    private var _followLocation = MutableStateFlow(true)

    val isTrackingRoute = _isTrackingRoute.asStateFlow()
    val route = _route.asStateFlow()
    val hasRoute = _hasRoute.asStateFlow()
    val locationEnabled = _locationEnabled.asStateFlow()
    val followLocation = _followLocation.asStateFlow()

    private var job: Job? = null

    private val locations = trackLocation().shareIn(
        scope = viewModelScope,
        replay = 1,
        started = SharingStarted.WhileSubscribed()
    )

    val locationProvider: IMyLocationProvider = LocationProvider(
        scope = viewModelScope,
        locations = locations,
    )

    val initialMapCenter: IGeoPoint = GeoPoint(52.087927, 5.113630)
    val mapCenter = MutableStateFlow(initialMapCenter)

    fun onPoiClicked(poi: Poi){

    }

    fun stopTrackRoute() {
        if (job?.isActive == true) {
            _isTrackingRoute.value = false
            job?.cancel()
        }
    }

    internal class LocationProvider(
        private val scope: CoroutineScope,
        private val locations: Flow<GPSLocation>,
    ): IMyLocationProvider {
        private var lastKnownLocation: GPSLocation? = null
        private var job: Job? = null

        override fun startLocationProvider(myLocationConsumer: IMyLocationConsumer?): Boolean {
            if (job?.isActive == true) return true

            job = scope.launch {
                locations
                    .onEach {
                        myLocationConsumer?.onLocationChanged(it, this@LocationProvider)
                    }
                    .collect { location -> lastKnownLocation = location }
            }
            return true
        }

        override fun stopLocationProvider() {
            if (job?.isActive == true) {
                job?.cancel()
            }
        }

        override fun getLastKnownLocation(): GPSLocation? = lastKnownLocation

        override fun destroy() = stopLocationProvider()
    }
}