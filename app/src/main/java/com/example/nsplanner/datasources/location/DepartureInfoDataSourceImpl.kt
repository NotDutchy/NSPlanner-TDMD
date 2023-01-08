package com.example.nsplanner.datasources.location

<<<<<<< HEAD:app/src/main/java/com/example/nsplanner/datasources/DepartureInfoDataSourceImpl.kt
import android.util.Log
=======
import com.example.nsplanner.datasources.departure.DepartureInfoDataSource
>>>>>>> functionalitycheck:app/src/main/java/com/example/nsplanner/datasources/location/DepartureInfoDataSourceImpl.kt
import com.example.nsplanner.datasources.mapper.ToDepartureList
import com.example.nsplanner.datasources.network.DepartureInfoApiService
import com.example.nsplanner.domain.entities.Departure
import javax.inject.Inject

class DepartureInfoDataSourceImpl @Inject constructor(
    private val departureInfoApiService: DepartureInfoApiService,
): DepartureInfoDataSource {

    override suspend fun getDepartureInfoForStation(stationCode: String): List<Departure> {
        val response = departureInfoApiService.getSpecificStationDepartures(stationCode)
        Log.d("API SOURCE", response.body().toString())
        return response.body()?.ToDepartureList() ?: throw Exception()
    }

}