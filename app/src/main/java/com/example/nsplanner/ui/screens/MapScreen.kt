package com.example.nsplanner.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.material.Button
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.nsplanner.R
//import com.example.nsplanner.di.MapViewModelFactory
import com.example.nsplanner.domain.entities.Poi
import com.example.nsplanner.domain.managers.RouteManager
import com.example.nsplanner.ui.components.OSMMap
import com.example.nsplanner.ui.viewmodels.MapViewModel
import dagger.hilt.android.lifecycle.HiltViewModel

@Composable
fun MapScreen(
    viewModel: MapViewModel = hiltViewModel(),
    modifier: Modifier = Modifier,
    onPoiClicked: (Poi) -> Unit
){
    val locationProvider = remember { viewModel.locationProvider }

    val isTrackingRoute by viewModel.isTrackingRoute.collectAsState()
    val route by viewModel.route.collectAsState()
    val routeActive by viewModel.hasRoute.collectAsState()
    val isMyLocationEnabled by viewModel.locationEnabled.collectAsState()
    val isFollowLocationEnabled by viewModel.followLocation.collectAsState()
    val pois by viewModel.pois.collectAsState()

    viewModel.onPoiClicked = onPoiClicked

    Surface(
        modifier = modifier.fillMaxSize()
    ) {
        OSMMap(
            initialMapCenter = viewModel.initialMapCenter,
            locationProvider = locationProvider,
            onMapCenterChanged = { center -> viewModel.mapCenter.value = center},
            onPOIClicked = { poi ->  onPoiClicked(poi)},

            isMyLocationEnabled = isMyLocationEnabled,
            isFollowLocationEnabled = isFollowLocationEnabled,
            route = route,
            pois = pois
        )
        if(routeActive){
            Column(
                modifier = Modifier
                    .padding(top = 20.dp, start = 20.dp, end = 200.dp, bottom = 630.dp)
                    .background(MaterialTheme.colors.background)
                    .padding(10.dp)
            ) {
                Text(text = "${stringResource(R.string.distance)}: ${RouteManager.km} km")
                Text(text = stringResource(id = R.string.time) + ": " + RouteManager.time)
            }
        }
    }
}