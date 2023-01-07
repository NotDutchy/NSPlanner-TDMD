package nl.avans.nsplanner.data.datasources.openmeteo

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.serialization.kotlinx.json.*

import io.ktor.client.engine.cio.*
import io.ktor.client.request.*
import kotlinx.serialization.json.Json

class OpenMeteoDataSource {
    suspend fun fetchCurrentWeatherData(
        latitude: Double,
        longitude: Double,
    ): Result<OpenMeteoForecastData> = runCatching {
        withContext(Dispatchers.IO) {
            val client = HttpClient(CIO) {
                install(ContentNegotiation) {
                    json(Json{
                        ignoreUnknownKeys = true
                    })
                }
            }
            val weatherData: OpenMeteoForecastData = client.get(
                "https://api.open-meteo.com/v1/forecast?latitude=${String.format("%.2f", latitude)}&longitude=${String.format("%.2f", longitude)}&current_weather=true",
            ).body()

            client.close()

            weatherData
        }
    }
}