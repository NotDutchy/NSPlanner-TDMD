package nl.avans.nsplanner.data.datasources.entities

data class Poi(
    val id: Int? = null,
    val name: String,
    val location: Location,
)