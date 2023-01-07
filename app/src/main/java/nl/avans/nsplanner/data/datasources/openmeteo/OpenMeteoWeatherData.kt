package nl.avans.nsplanner.data.datasources.openmeteo

import kotlinx.serialization.Serializable

/* Example data from https://api.open-meteo.com/v1/forecast?latitude=52.3738&longitude=4.8910&current_weather=true
{
  "latitude": 52.38,
  "longitude": 4.9,
  "generationtime_ms": 0.21004676818847656,
  "utc_offset_seconds": 0,
  "timezone": "GMT",
  "timezone_abbreviation": "GMT",
  "elevation": 17,
  "current_weather": {
    "temperature": 11.2,
    "windspeed": 15.5,
    "winddirection": 162,
    "weathercode": 2,
    "time": "2022-11-16T15:00"
  }
}
 */

@Serializable
data class OpenMeteoWeatherData(
    val temperature: Double,
    val windspeed: Double,
    val winddirection: Double,
    val weathercode: Int,
    val time: String,
)
