package nl.avans.nsplanner.data.datasources.local

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.PrimaryKey
import nl.avans.nsplanner.data.datasources.entities.Location

@Entity(tableName = "locations")
data class PoiDTO(
    @PrimaryKey(autoGenerate = true)
    val _id: Int? = null,
    val name: String,
    @Embedded
    val location: Location,
)