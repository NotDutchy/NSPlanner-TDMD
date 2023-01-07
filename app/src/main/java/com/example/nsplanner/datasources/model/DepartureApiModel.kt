package com.example.nsplanner.datasources.model

import com.google.gson.annotations.SerializedName
import java.util.Date

data class DepartureResponseApiModel(
    val payload: DeparturePayloadApiModel
)

data class DeparturePayloadApiModel(
    val departures: List<DepartureApiModel>
)

data class DepartureApiModel(
    val direction: String,
    val name: String,
    @SerializedName("actualDateTime") val date: String,
    @SerializedName("actualTrack") val track: String,
    val cancelled: Boolean,
    val routeStations: List<RouteStationApiModel>,
    val trainCategory: String,
    val departureStatus: String,
)

data class RouteStationApiModel(
    @SerializedName("uicCode") val code: String,
    @SerializedName("mediumName") val name: String,
)