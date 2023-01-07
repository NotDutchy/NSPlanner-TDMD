package nl.avans.nsplanner.data.datasources.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PoiDao {
    @Query("SELECT * FROM locations")
    fun getAllPois(): Flow<List<PoiDTO>>

    @Insert
    fun savePOIs(vararg locations: PoiDTO)

    @Delete
    fun deletePOIs(vararg locations: PoiDTO)
}