package com.example.nsplanner.ui.viewmodels

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.nsplanner.domain.entities.Departure
import com.example.nsplanner.domain.usecases.GetAllDeparturesForStationUsecase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class InfoScreenViewmodel @Inject constructor(
    private val getAllDeparturesForStationUsecase: GetAllDeparturesForStationUsecase
) : ViewModel() {

    private val _currentDepartureList = MutableLiveData<List<Departure>>()
    val currentDepartureList: LiveData<List<Departure>> = _currentDepartureList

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
}