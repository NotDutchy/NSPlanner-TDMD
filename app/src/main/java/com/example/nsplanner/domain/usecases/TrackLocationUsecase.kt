package com.example.nsplanner.domain.usecases

import com.example.nsplanner.domain.repositories.LocationRepository
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.map

class TrackLocationUsecase (
    private val repo: LocationRepository
    )
{
    operator fun invoke() = repo.trackCurrentGPSLocation()
        .map{it.getOrNull()}
        .filterNotNull()
}