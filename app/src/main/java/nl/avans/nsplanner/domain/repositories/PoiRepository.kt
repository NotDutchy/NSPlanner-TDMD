package nl.avans.nsplanner.domain.repositories

import kotlinx.coroutines.flow.Flow
import nl.avans.nsplanner.data.datasources.entities.Poi

interface PoiRepository {
    val getAllPois: Flow<List<Poi>>

    suspend fun savePoi(poi: Poi)

    suspend fun deletePoi(poi: Poi)
}