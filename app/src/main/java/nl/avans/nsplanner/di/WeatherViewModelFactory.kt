package nl.avans.nsplanner.di

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import nl.avans.nsplanner.ui.viewmodels.WeatherViewModel
import nl.avans.nsplanner.data.datasources.location.FusedLocationDataSource
import nl.avans.nsplanner.data.datasources.openmeteo.OpenMeteoDataSource
import nl.avans.nsplanner.data.repositories.FusedLocationRepository
import nl.avans.nsplanner.data.repositories.OpenMeteoRepository
import nl.avans.nsplanner.domain.usecases.GetCurrentWeatherInfoAtLocationUsecase
import nl.avans.nsplanner.domain.usecases.GetCurrentWeatherInfoAtTrackedLocationUsecase
import nl.avans.nsplanner.domain.usecases.GetCurrentWeatherInfoUsecase
import nl.avans.nsplanner.domain.usecases.GetLocationUsecase

class WeatherViewModelFactory(
    private val context: Context,
): ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(WeatherViewModel::class.java)) {
            val openMeteoRepository = OpenMeteoRepository(
                datasource = OpenMeteoDataSource()
            )
            val locationRepository = FusedLocationRepository(
                datasource = FusedLocationDataSource(context)
            )
            return WeatherViewModel(
                getCurrentWeatherInfoAtLocation = GetCurrentWeatherInfoAtLocationUsecase(
                    getLocation = GetLocationUsecase(
                        locationRepository = locationRepository
                    ),
                    getCurrentWeather = GetCurrentWeatherInfoUsecase(
                        weatherRepository = openMeteoRepository
                    )
                ),
                getCurrentWeatherInfoAtTrackedLocation = GetCurrentWeatherInfoAtTrackedLocationUsecase(
                    locationRepository = locationRepository,
                    weatherRepository = openMeteoRepository,
                )
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}