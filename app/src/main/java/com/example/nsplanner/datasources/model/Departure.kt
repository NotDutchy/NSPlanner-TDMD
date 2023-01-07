package com.example.nsplanner.datasources.model

import java.util.*

data class Departure(
    val direction: String,
    val track: String,
    val departureTime: Date,
    val cancelled: Boolean
)