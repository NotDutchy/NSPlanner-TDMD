package com.example.nsplanner.domain.entities

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class RouteStation(
    val name: String,
    val code: String
) : Parcelable
