package com.example.nsplanner.domain.usecases

import com.example.nsplanner.domain.entities.Departure
import com.example.nsplanner.domain.repositories.DepartureRepository

class GetAllDeparturesForStationUsecase(
    private val repository: DepartureRepository
) {
    suspend operator fun invoke(station: String): Result<List<Departure>> =
        repository.getAllStationDepartures(station)
}