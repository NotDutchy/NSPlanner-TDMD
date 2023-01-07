package com.example.nsplanner.datasources.model

import com.google.gson.annotations.SerializedName
import java.util.Date

data class DepartureApiModel(
    val direction: String,
    val name: String,
    val departureTime: Date,
    val departureTrack: Int,
    val trainType: String,
    val cancelled: Boolean,
    val departureStatus: String,
    val routeStations: List<RouteStation>
)

data class RouteStation(
    @SerializedName("mediumName")
    val name: String,
    @SerializedName("uicCode")
    val uicCode: Int
)