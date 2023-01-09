package com.example.nsplanner.datasources.departure.mapper

import android.os.Build
import androidx.annotation.RequiresApi
import com.example.nsplanner.datasources.model.DepartureResponseApiModel
import com.example.nsplanner.datasources.model.RouteStationApiModel
import com.example.nsplanner.datasources.model.StationEntity
import com.example.nsplanner.domain.entities.*
import com.example.nsplanner.domain.managers.LocationManager
import java.time.LocalDateTime

fun DepartureResponseApiModel.ToDepartureList(): List<Departure> {
    val list = mutableListOf<Departure>()

    val departures = this.payload.departures

    departures.forEach { dept ->

        list.add(
            Departure(
                direction = dept.direction,
                name = dept.name,
                track = dept.track,
                departureTime = dept.date,
                cancelled = dept.cancelled,
                routeStations = listToRouteStation(dept.routeStations),
                trainCategory = dept.trainCategory,
                departureStatus = dept.departureStatus
            )
        )
    }
    return list.toList()
}

fun listToRouteStation(stations: List<RouteStationApiModel>): List<RouteStation> {
    val list = mutableListOf<RouteStation>()
    stations.forEach {
        list.add(it.toRouteStation())
    }
    return list.toList()
}

fun RouteStationApiModel.toRouteStation(): RouteStation {
    return RouteStation(
        name = this.name,
        code = this.code
    )
}

fun Poi.ToStationEntity(): StationEntity {
    return StationEntity(
        id = this.id
    )
}

fun List<StationEntity>.toStringList(): List<String> {
    val stringList = mutableListOf<String>()

    this.forEach { stationEntity ->
        stringList.add(stationEntity.id)
    }

    return stringList
}