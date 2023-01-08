package com.example.nsplanner.domain.repositories

import com.example.nsplanner.domain.entities.Departure
import com.example.nsplanner.domain.entities.RouteStation

interface DepartureRepository {
    suspend fun getAllStationDepartures(station: String): Result<List<Departure>>
}