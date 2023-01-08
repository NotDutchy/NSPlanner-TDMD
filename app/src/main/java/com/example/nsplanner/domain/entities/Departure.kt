package com.example.nsplanner.domain.entities

import kotlinx.parcelize.Parcelize
import java.util.*

@Parcelize
data class Departure(
    val direction: String,
    val name: String,
    val departureTime: String,
    val track: String,
    val cancelled: Boolean,
    val routeStations: List<RouteStation>,
    val trainCategory: String,
    val departureStatus: String
)

data class RouteStation(
    val name: String,
    val code: String
)