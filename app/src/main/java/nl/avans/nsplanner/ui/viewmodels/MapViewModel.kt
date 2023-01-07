package nl.avans.nsplanner.ui.viewmodels

import android.location.Location as GPSLocation
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import nl.avans.nsplanner.data.datasources.entities.Poi
import nl.avans.nsplanner.domain.usecases.DeletePoiUsecase
import nl.avans.nsplanner.domain.usecases.GetAllPoisUsecase
import nl.avans.nsplanner.domain.usecases.SavePoiUsecase
import nl.avans.nsplanner.domain.usecases.TrackGPSLocationUsecase
import org.osmdroid.api.IGeoPoint
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.overlay.mylocation.IMyLocationConsumer
import org.osmdroid.views.overlay.mylocation.IMyLocationProvider

class MapViewModel(
    trackGPSLocation: TrackGPSLocationUsecase,
    getAllPois: GetAllPoisUsecase,
    private val savePoi: SavePoiUsecase,
    private val deletePoi: DeletePoiUsecase,
): ViewModel() {
//    // TODO: Move to POI repository
//    private val avans = POI(
//        name = "Avans",
//        location = Location(51.5856, 4.7925),
//    )
//
//    // TODO: Move to POI repository
//    private val breda = POI(
//        name = "Breda",
//        location = Location(51.5719, 4.7683),
//    )
//
//    // TODO: Move to POI repository
//    private val amsterdam = POI(
//        name = "Amsterdam",
//        location = Location(52.3676, 4.9041),
//    )
//
//    // TODO: Move to POI repository
//    private val cities = listOf(
//        avans,
//        breda,
//        amsterdam,
//    )

    private val _pois = MutableStateFlow(listOf<Poi>())
    private val _isTrackingRoute = MutableStateFlow(false)
    private val _route = MutableStateFlow(listOf<GeoPoint>())

    // Note: Transform Flow into SharedFlow to share the flow between
    //       the location provider and route tracking
    // TODO: often the datasource should already expose it as shared flow
    //       that surives during the lifetime of the applications!!!
    private val locations = trackGPSLocation().shareIn(
        scope = viewModelScope,
        replay = 1,
        started = SharingStarted.WhileSubscribed()
    )

    // TODO: merge into single uiState
    val pois = _pois.asStateFlow()
    val route = _route.asStateFlow()
    val isTrackingRoute = _isTrackingRoute.asStateFlow()
    val locationProvider: IMyLocationProvider = LocationProvider(
        scope = viewModelScope,
        locations = locations,
    )

    val initialMapCenter: IGeoPoint = GeoPoint(51.5856, 4.7925) // Avans
    val mapCenter = MutableStateFlow(initialMapCenter)

    init {
        viewModelScope.launch {
            getAllPois().collect {
                _pois.value = it
            }
        }
    }

    fun addPoi(poi: Poi) {
        viewModelScope.launch {
            savePoi(poi)
        }
    }

    fun removePoi(poi: Poi) {
        viewModelScope.launch {
            deletePoi(poi)
        }
    }

    private var job: Job? = null

    fun startTrackRoute() {
        if (job?.isActive == true) return

        _isTrackingRoute.value = true

        job = viewModelScope.launch {
            locations.collect {
                _route.value = (route.value + GeoPoint(it.latitude, it.longitude)).takeLast(20)
            }
        }
    }

    fun stopTrackRoute() {
        if (job?.isActive == true) {
            _isTrackingRoute.value = false
            job?.cancel()
            _route.value = listOf()
        }
    }

    // Note: We use our own location provider because we want to use the
    //       Fused Location Provider API (safe battery) instead of the
    //       LocationManager based location provider of OSMDroid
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