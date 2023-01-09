package com.example.nsplanner.datasources.repos

import com.example.nsplanner.datasources.departure.DepartureInfoDataSource
import com.example.nsplanner.domain.entities.Departure
import com.example.nsplanner.domain.repositories.DepartureRepository

class DepartureRepositoryImpl(
    private val datasource: DepartureInfoDataSource
) : DepartureRepository {

    /**
     * > The function `getAllStationDepartures` takes a `station` as a parameter and returns a
     * `Result<List<Departure>>`
     *
     * The function is `suspend` which means it can be called from a coroutine
     *
     * @param station The station you want to get departures for.
     * @return Result<List<Departure>>
     */
    override suspend fun getAllStationDepartures(station: String): Result<List<Departure>> {
        return runCatching {
            datasource.getDepartureInfoForStation(station)
        }
    }
}