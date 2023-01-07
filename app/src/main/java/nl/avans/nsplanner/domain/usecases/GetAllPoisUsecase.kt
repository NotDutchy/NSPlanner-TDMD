package nl.avans.nsplanner.domain.usecases

import nl.avans.nsplanner.domain.repositories.PoiRepository

class GetAllPoisUsecase(
    private val poiRepository: PoiRepository,
) {
    operator fun invoke() = poiRepository.getAllPois
}
