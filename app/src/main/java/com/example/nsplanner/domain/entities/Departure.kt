package com.example.nsplanner.domain.entities

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import java.time.LocalDateTime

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
) : Parcelable

