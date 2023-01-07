package nl.avans.nsplanner.data.repositories

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import nl.avans.nsplanner.data.datasources.local.LocalDatabase
import nl.avans.nsplanner.data.datasources.local.PoiDTO
import nl.avans.nsplanner.data.datasources.entities.Poi
import nl.avans.nsplanner.domain.repositories.PoiRepository

class LocalPoiRepository(
    private val database: LocalDatabase,
): PoiRepository {
    private val poiDao by lazy { database.poiDao() }

    override val getAllPois
        get() = poiDao.getAllPois().map { pois -> pois.map { it.toDomain() } }

    override suspend fun savePoi(poi: Poi) = withContext(Dispatchers.IO) {
        poiDao.savePOIs(poi.toDTO())
    }

    override suspend fun deletePoi(poi: Poi) = withContext(Dispatchers.IO) {
        poiDao.deletePOIs(poi.toDTO())
    }
}

fun Poi.toDTO() = PoiDTO(
    _id = this.id,
    name = this.name,
    location = this.location,
)

fun PoiDTO.toDomain() = Poi(
    id = this._id,
    name = this.name,
    location = this.location,
)