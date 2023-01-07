package nl.avans.nsplanner.di

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import nl.avans.nsplanner.data.datasources.local.LocalDatabase
import nl.avans.nsplanner.data.datasources.location.FusedLocationDataSource
import nl.avans.nsplanner.data.repositories.FusedLocationRepository
import nl.avans.nsplanner.data.repositories.LocalPoiRepository
import nl.avans.nsplanner.domain.usecases.*
import nl.avans.nsplanner.ui.viewmodels.MapViewModel

class MapViewModelFactory(
    private val context: Context,
): ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MapViewModel::class.java)) {
            val poiRepository = LocalPoiRepository(
                database = LocalDatabase.getInstance(context),
            )

            val locationRepository = FusedLocationRepository(
                datasource = FusedLocationDataSource(context)
            )

            return MapViewModel(
                trackGPSLocation = TrackGPSLocationUsecase(
                    locationRepository = locationRepository
                ),
                getAllPois = GetAllPoisUsecase(
                    poiRepository = poiRepository,
                ),
                savePoi = SavePoiUsecase(
                    poiRepository = poiRepository,
                ),
                deletePoi = DeletePoiUsecase(
                    poiRepository = poiRepository,
                ),
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}