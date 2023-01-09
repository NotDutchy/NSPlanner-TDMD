package com.example.nsplanner.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.nsplanner.R
import com.example.nsplanner.domain.entities.Poi
import com.example.nsplanner.domain.managers.LocationManager
import com.example.nsplanner.ui.components.StationItem
import com.example.nsplanner.ui.viewmodels.FavouritesViewModel
import com.example.nsplanner.ui.viewmodels.InfoScreenViewmodel

@Composable
fun FavouriteScreen(
    viewmodel: FavouritesViewModel = hiltViewModel(),
    modifier: Modifier = Modifier,
    onStationSelected: (Poi) -> Unit
){
    Column(
        modifier = modifier
            .fillMaxSize()
            .fillMaxWidth()
            .padding(10.dp)
    ) {
        Text(stringResource(id = R.string.favourites), fontSize = 18.sp, fontWeight = FontWeight.Bold)
        LazyColumn(
            modifier = modifier
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ){
            items(viewmodel.getFavourites()){ station ->
                StationItem(poi = station, onClick = onStationSelected)
            }
        }
    }
}