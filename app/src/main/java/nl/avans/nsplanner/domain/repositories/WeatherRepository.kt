package nl.avans.nsplanner.domain.repositories

import nl.avans.nsplanner.data.datasources.entities.Location
import nl.avans.nsplanner.data.datasources.entities.WeatherInfo

interface WeatherRepository {
    suspend fun getCurrentWeatherInfo(
        location: Location,
    ): Result<WeatherInfo>
}