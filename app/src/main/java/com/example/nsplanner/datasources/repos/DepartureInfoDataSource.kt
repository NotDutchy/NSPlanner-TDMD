package com.example.nsplanner.datasources.repos

import com.example.nsplanner.datasources.model.Departure

interface DepartureInfoDataSource {
    suspend fun getDepartureInfoForTrain(stationCode: String): List<Departure>
}