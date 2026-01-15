package com.example.nsplanner.domain.usecases

import com.example.nsplanner.datasources.repos.LocationRepo
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.map

class TrackLocationUsecase (
    private val repo: LocationRepo
    )
{
    operator fun invoke() = repo.trackCurrentGPSLocation()
        .map{it.getOrNull()}
        .filterNotNull()
}