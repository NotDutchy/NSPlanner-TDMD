package com.example.nsplanner.domain.entities

import java.util.*

data class Departure(
    val direction: String,
    val track: String,
    val departureTime: Date,
    val cancelled: Boolean
)