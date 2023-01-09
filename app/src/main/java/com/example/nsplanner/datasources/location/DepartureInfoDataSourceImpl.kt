package com.example.nsplanner.datasources.location


import android.util.Log
import com.example.nsplanner.datasources.departure.DepartureInfoDataSource
import com.example.nsplanner.datasources.departure.mapper.ToDepartureList
import com.example.nsplanner.datasources.network.DepartureInfoApiService
import com.example.nsplanner.domain.entities.Departure
import javax.inject.Inject

class DepartureInfoDataSourceImpl @Inject constructor(
    private val departureInfoApiService: DepartureInfoApiService,
): DepartureInfoDataSource {

    /**
     * > The function gets the departure information for a specific station from the API and returns a
     * list of Departure objects
     *
     * @param stationCode The station code of the station you want to get departures for.
     * @return A list of Departure objects
     */
    override suspend fun getDepartureInfoForStation(stationCode: String): List<Departure> {
        val response = departureInfoApiService.getSpecificStationDepartures(stationCode)
        Log.d("API SOURCE", response.body().toString())
        return response.body()?.ToDepartureList() ?: throw Exception()
    }

}