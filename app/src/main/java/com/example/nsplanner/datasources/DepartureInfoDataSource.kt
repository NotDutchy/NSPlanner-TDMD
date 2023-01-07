package com.example.nsplanner.datasources

import com.example.nsplanner.domain.entities.Departure

interface DepartureInfoDataSource {
    suspend fun getDepartureInfoForTrain(stationCode: String): List<Departure>
}