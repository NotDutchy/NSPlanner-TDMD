package com.example.nsplanner.ui.viewmodels

import androidx.lifecycle.ViewModel
import com.example.nsplanner.datasources.database.StationDao
import com.example.nsplanner.datasources.departure.mapper.toStringList
import com.example.nsplanner.domain.entities.Poi
import com.example.nsplanner.domain.managers.StationManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.runBlocking
import javax.inject.Inject

@HiltViewModel
class FavouritesViewModel @Inject constructor(
    private val dao: StationDao
): ViewModel() {

    fun getFavourites(): ArrayList<Poi>{
        val favs = dao.getAll().toStringList()

        val favStations = arrayListOf<Poi>()
        for(station in StationManager.stations){
            if(favs.contains(station.id)){
                favStations.add(station)
            }
        }
        return favStations
    }
}