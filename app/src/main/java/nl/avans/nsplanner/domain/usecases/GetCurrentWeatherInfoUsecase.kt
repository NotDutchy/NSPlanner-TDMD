package nl.avans.nsplanner.domain.usecases

import nl.avans.nsplanner.data.datasources.entities.Location
import nl.avans.nsplanner.domain.repositories.WeatherRepository

class GetCurrentWeatherInfoUsecase(
    private val weatherRepository: WeatherRepository,
) {
    suspend operator fun invoke(
        location: Location,
    ) = weatherRepository.getCurrentWeatherInfo(location)
}

