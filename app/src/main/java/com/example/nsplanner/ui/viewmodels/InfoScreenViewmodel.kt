package com.example.nsplanner.ui.viewmodels

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.nsplanner.datasources.database.StationDao
import com.example.nsplanner.datasources.departure.mapper.ToStationEntity
import com.example.nsplanner.domain.entities.Departure
import com.example.nsplanner.domain.entities.Poi
import com.example.nsplanner.domain.usecases.GetAllDeparturesForStationUsecase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class InfoScreenViewmodel @Inject constructor(
    private val getAllDeparturesForStationUsecase: GetAllDeparturesForStationUsecase,
    private val dao: StationDao,
) : ViewModel() {

    private var _currentDepartureList = MutableLiveData<List<Departure>>()
    val currentDepartureList: LiveData<List<Departure>> = _currentDepartureList

    var state = MutableStateFlow(false)
    val stateFlow = state.asStateFlow()

    suspend fun getDeparturesForStation(station: String) {
        withContext(Dispatchers.IO) {
            val result = getAllDeparturesForStationUsecase(station)
            result.fold(
                onSuccess = { departureList ->
                    _currentDepartureList.postValue(departureList)
                },
                onFailure = { error ->
                    Log.e("InfoViewmodel", error.toString())
                }
            )
        }
    }

    fun favouriteStation(poi: Poi){
        dao.insert(poi.ToStationEntity())
    }

    fun unfavouriteStation(poi: Poi){
        dao.delete(poi.ToStationEntity())
    }
}