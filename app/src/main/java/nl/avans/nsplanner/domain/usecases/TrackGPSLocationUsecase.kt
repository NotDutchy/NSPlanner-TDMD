package nl.avans.nsplanner.domain.usecases

import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.map
import nl.avans.nsplanner.domain.repositories.LocationRepository

class TrackGPSLocationUsecase(
    private val locationRepository: LocationRepository,
) {
    operator fun invoke() = locationRepository.trackCurrentGPSLocation()
        .map { it.getOrNull() }
        .filterNotNull()
}

