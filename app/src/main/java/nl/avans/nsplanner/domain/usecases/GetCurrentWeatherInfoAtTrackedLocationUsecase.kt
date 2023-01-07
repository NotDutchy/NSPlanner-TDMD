package nl.avans.nsplanner.domain.usecases

import kotlinx.coroutines.flow.map
import nl.avans.nsplanner.domain.repositories.LocationRepository
import nl.avans.nsplanner.domain.repositories.WeatherRepository

class GetCurrentWeatherInfoAtTrackedLocationUsecase(
    private val locationRepository: LocationRepository,
    private val weatherRepository: WeatherRepository,
) {
    operator fun invoke() = locationRepository.trackCurrentLocation()
        .map { result ->
            result.fold(
                onSuccess = {
                    weatherRepository.getCurrentWeatherInfo(it)
                },
                onFailure = { exception -> Result.failure(exception) }
            )
        }
}

