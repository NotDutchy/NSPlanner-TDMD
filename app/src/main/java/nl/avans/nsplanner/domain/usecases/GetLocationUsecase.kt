package nl.avans.nsplanner.domain.usecases

import nl.avans.nsplanner.domain.repositories.LocationRepository

class GetLocationUsecase(
    private val locationRepository: LocationRepository,
) {
    // suspend operator fun invoke() = locationRepository.getLastLocation()
    suspend operator fun invoke() = locationRepository.getCurrentLocation()
}

