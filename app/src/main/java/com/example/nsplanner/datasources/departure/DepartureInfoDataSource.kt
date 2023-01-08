package com.example.nsplanner.datasources.departure

import com.example.nsplanner.domain.entities.Departure

interface DepartureInfoDataSource {
    suspend fun getDepartureInfoForStation(stationCode: String): List<Departure>
}