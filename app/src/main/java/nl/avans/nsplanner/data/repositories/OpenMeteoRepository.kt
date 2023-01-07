package nl.avans.nsplanner.data.repositories

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import nl.avans.nsplanner.data.datasources.openmeteo.OpenMeteoDataSource
import nl.avans.nsplanner.data.datasources.entities.Location
import nl.avans.nsplanner.data.datasources.entities.WeatherInfo
import nl.avans.nsplanner.domain.repositories.WeatherRepository

class OpenMeteoRepository(
    private val datasource: OpenMeteoDataSource
): WeatherRepository {
    override suspend fun getCurrentWeatherInfo(
        location: Location,
    ): Result<WeatherInfo> = withContext(Dispatchers.IO) {
        datasource.fetchCurrentWeatherData(
            latitude = location.latitude,
            longitude = location.longitude,
        ).map { data ->
            with(data) {
                WeatherInfo(
                    location = Location(
                        latitude = latitude,
                        longitude = longitude,
                    ),
                    temperature = currentWeather.temperature,
                )
            }
        }
    }
}