package com.example.nsplanner.di

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.nsplanner.datasources.location.LocationDataSource
import com.example.nsplanner.datasources.repos.FusedLocationRepo
import com.example.nsplanner.domain.entities.Poi
import com.example.nsplanner.domain.usecases.GetAllDeparturesForStationUsecase
import com.example.nsplanner.domain.usecases.TrackLocationUsecase
import com.example.nsplanner.ui.viewmodels.MapViewModel
import javax.inject.Inject

/*
class MapViewModelFactory(
    private val context: Context,
): ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T{
        if(modelClass.isAssignableFrom(MapViewModel::class.java)){
            val locationRepository = FusedLocationRepo(
                datasource = LocationDataSource(context)
            )

            return MapViewModel(
                trackLocation = TrackLocationUsecase(
                    repo = locationRepository
                ),
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}*/
