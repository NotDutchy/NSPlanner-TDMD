package com.example.nsplanner.ui.viewmodels

import android.location.Location as GPSLocation
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nsplanner.domain.managers.StationManager
import com.example.nsplanner.domain.entities.Poi
import com.example.nsplanner.domain.managers.LocationManager
import com.example.nsplanner.di.builders.RouteBuilder
import com.example.nsplanner.domain.usecases.GetAllDeparturesForStationUsecase
import com.example.nsplanner.domain.usecases.TrackLocationUsecase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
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

    var arrived = false

    lateinit var onPoiClicked: (Poi) -> Unit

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

    var job: Job? = null

    init{
        _pois.value = StationManager.stations
        RouteBuilder.vm = this
    }

    fun startRoute(poi: Poi){
        if(_hasRoute.value){
            job?.cancel()
        }else{
            _hasRoute.value = true
        }
        arrived = false
        _isTrackingRoute.value = true
        job = viewModelScope.launch{
            while (true){
                drawRoute(poi)
                mapCenter.value = GeoPoint(locationProvider.lastKnownLocation)
                if(LocationManager.calculateDistance(poi)* 1000 < 80){
                    if(!arrived){
                        arrived = true
                        onPoiClicked(poi)
                    }
                    stopRoute()
                }
                delay(1000)
            }
        }
    }

    private fun drawRoute(poi: Poi){
        val selectedRoute = arrayListOf<GeoPoint>()
        selectedRoute.add(GeoPoint(locationProvider.lastKnownLocation.latitude, locationProvider.lastKnownLocation.longitude))
        selectedRoute.add(GeoPoint(poi.location.latitude, poi.location.longitude))
        _route.value = selectedRoute
    }

    private fun stopRoute(){
        _hasRoute.value = false
        _route.value = listOf()
        job?.cancel()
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
                    .collect { location ->
                        lastKnownLocation = location
                        LocationManager.lastLocation = location
                    }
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