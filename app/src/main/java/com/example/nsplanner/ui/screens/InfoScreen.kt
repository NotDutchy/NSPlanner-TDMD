package com.example.nsplanner.ui.screens

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.nsplanner.domain.entities.Poi
import com.example.nsplanner.ui.components.DepartureItem
import com.example.nsplanner.ui.viewmodels.InfoScreenViewmodel

@Composable
fun InfoScreen(
    viewmodel: InfoScreenViewmodel = hiltViewModel(),
    modifier: Modifier = Modifier,
    poi: Poi
) {
    LaunchedEffect(key1 = true) {
        viewmodel.getDeparturesForStation(poi.id)
        Log.d("INFOSCREEN", viewmodel.currentDepartureList.toString())
    }

    val currentDepartures = viewmodel.currentDepartureList.observeAsState()

    Column() {
        Text(text = poi.name, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        currentDepartures.value?.let { departures ->
            LazyColumn(
                modifier = modifier.padding(10.dp)
            ) {
                items(items = departures) { departure ->
                    DepartureItem(departure = departure)
                }
            }
        }
    }
}