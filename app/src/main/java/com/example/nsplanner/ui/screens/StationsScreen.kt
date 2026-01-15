package com.example.nsplanner.ui.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.nsplanner.domain.entities.Poi
import com.example.nsplanner.domain.managers.StationManager
import com.example.nsplanner.ui.components.StationItem

@Composable
fun StationsScreen(
    modifier: Modifier = Modifier,
    onStationSelected: (Poi) -> Unit
){
    LazyColumn(
        modifier = modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ){
        items(StationManager.stations){ station ->
            StationItem(poi = station, onClick = onStationSelected)
        }
    }
}