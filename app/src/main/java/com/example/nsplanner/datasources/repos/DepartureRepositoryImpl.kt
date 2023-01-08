package com.example.nsplanner.datasources.repos

import com.example.nsplanner.datasources.DepartureInfoDataSource
import com.example.nsplanner.domain.entities.Departure
import com.example.nsplanner.domain.repositories.DepartureRepository

class DepartureRepositoryImpl(
    private val datasource: DepartureInfoDataSource
) : DepartureRepository {

    override suspend fun getAllDepartures(): Result<List<Departure>> {
        TODO("Not yet implemented")
    }
}