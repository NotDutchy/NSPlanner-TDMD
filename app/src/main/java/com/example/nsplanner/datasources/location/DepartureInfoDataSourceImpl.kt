package com.example.nsplanner.datasources.location

import com.example.nsplanner.datasources.departure.DepartureInfoDataSource
import com.example.nsplanner.datasources.mapper.ToDepartureList
import com.example.nsplanner.datasources.network.DepartureInfoApiService
import com.example.nsplanner.domain.entities.Departure
import javax.inject.Inject

class DepartureInfoDataSourceImpl @Inject constructor(
    private val departureInfoApiService: DepartureInfoApiService,
): DepartureInfoDataSource {

    override suspend fun getDepartureInfoForStation(stationCode: String): List<Departure> {
        val response = departureInfoApiService.getSpecificStationDepartures(stationCode)
        return response.body()?.ToDepartureList() ?: throw Exception()
    }

}