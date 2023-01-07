package nl.avans.nsplanner.data.repositories

import nl.avans.nsplanner.data.datasources.entities.Location
import nl.avans.nsplanner.data.datasources.entities.WeatherInfo
import nl.avans.nsplanner.domain.repositories.WeatherRepository

class FakeWeatherRepository(private val weatherInfo: WeatherInfo): WeatherRepository {
    override suspend fun getCurrentWeatherInfo(
        location: Location,
    ): Result<WeatherInfo> = Result.success(weatherInfo)
}