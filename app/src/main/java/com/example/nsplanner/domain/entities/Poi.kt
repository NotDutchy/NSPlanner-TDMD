package com.example.nsplanner.domain.entities

import kotlinx.coroutines.flow.MutableStateFlow

data class Poi(
    val id: String,
    val name: String,
    val location: Location,
    var favourite: Boolean = false
)