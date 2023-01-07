package com.example.nsplanner.datasources.mapper

import com.example.nsplanner.datasources.model.DepartureResponseApiModel
import com.example.nsplanner.domain.entities.Departure

fun DepartureResponseApiModel.ToDepartureList(): List<Departure> {
    val list = mutableListOf<Departure>()

    val departures = this.payload.departures

    departures.forEach { dept ->
        list.add(
            Departure(
                direction = dept.direction,
                track = dept.track,
                departureTime = dept.date,
                cancelled = dept.cancelled
            )
        )
    }

    return list.toList()
}