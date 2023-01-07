package com.example.nsplanner.domain.entities

data class Poi(
    val id: Int? = null,
    val name: String,
    val info: String,
    val location: Location,
)