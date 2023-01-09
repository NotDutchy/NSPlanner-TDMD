package com.example.nsplanner.domain.usecases

import com.example.nsplanner.domain.entities.Departure
import com.example.nsplanner.domain.repositories.DepartureRepository

class GetAllDeparturesForStationUsecase(
    private val repository: DepartureRepository
) {
    /**
     * It takes a station name as a parameter, and returns a list of departures from that station
     *
     * @param station The station to get departures for.
     */
    suspend operator fun invoke(station: String): Result<List<Departure>> =
        repository.getAllStationDepartures(station)
}