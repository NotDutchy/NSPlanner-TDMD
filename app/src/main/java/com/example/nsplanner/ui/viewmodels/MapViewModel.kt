package com.example.nsplanner.ui.viewmodels

import android.location.Location as GPSLocation
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nsplanner.domain.managers.StationManager
import com.example.nsplanner.domain.entities.Poi
import com.example.nsplanner.domain.usecases.GetAllDeparturesForStationUsecase
import com.example.nsplanner.domain.usecases.TrackLocationUsecase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import org.osmdroid.api.IGeoPoint
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.overlay.mylocation.IMyLocationConsumer
import org.osmdroid.views.overlay.mylocation.IMyLocationProvider
import javax.inject.Inject

@HiltViewModel
class MapViewModel @Inject constructor (
    trackLocation: TrackLocationUsecase,
    getAllDeparturesForStationUsecase: GetAllDeparturesForStationUsecase
): ViewModel() {

    private var _isTrackingRoute = MutableStateFlow(false)
    private var _route = MutableStateFlow(listOf<GeoPoint>())
    private var _hasRoute = MutableStateFlow(false)
    private var _locationEnabled = MutableStateFlow(true)
    private var _followLocation = MutableStateFlow(true)
    private var _pois = MutableStateFlow(listOf<Poi>())

    val isTrackingRoute = _isTrackingRoute.asStateFlow()
    val route = _route.asStateFlow()
    val hasRoute = _hasRoute.asStateFlow()
    val locationEnabled = _locationEnabled.asStateFlow()
    val followLocation = _followLocation.asStateFlow()
    val pois = _pois.asStateFlow()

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

    init{
        _pois.value = StationManager.stations
    }

    fun onPoiClicked(poi: Poi){

    }

    fun startRoute(){
        val selectedRoute = arrayListOf<GeoPoint>()
        selectedRoute.add(GeoPoint(locationProvider.lastKnownLocation.latitude, locationProvider.lastKnownLocation.longitude))
        selectedRoute.add(GeoPoint(37.4073059, -122.0782745))
        _route.value = selectedRoute
        _isTrackingRoute.value = true
        _hasRoute.value = true
    }

    fun stopRoute(){
        _hasRoute.value = false
        _route.value = listOf()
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