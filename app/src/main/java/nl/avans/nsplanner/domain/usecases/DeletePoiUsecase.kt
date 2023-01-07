package nl.avans.nsplanner.domain.usecases

import nl.avans.nsplanner.data.datasources.entities.Poi
import nl.avans.nsplanner.domain.repositories.PoiRepository

class DeletePoiUsecase(
    private val poiRepository: PoiRepository,
) {
    suspend operator fun invoke(poi: Poi) = poiRepository.deletePoi(poi)
}
