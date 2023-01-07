package com.example.nsplanner.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.Button
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.remember
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.nsplanner.di.MapViewModelFactory
import com.example.nsplanner.ui.components.OSMMap
import com.example.nsplanner.ui.viewmodels.MapViewModel

@Composable
fun MapScreen(
    viewModel: MapViewModel = viewModel(
        factory = MapViewModelFactory(LocalContext.current)
    ),
    modifier: Modifier = Modifier,
){
    val locationProvider = remember { viewModel.locationProvider }

    val isTrackingRoute by viewModel.isTrackingRoute.collectAsState()
    val route by viewModel.route.collectAsState()
    val routeActive by viewModel.hasRoute.collectAsState()
    val isMyLocationEnabled by viewModel.locationEnabled.collectAsState()
    val isFollowLocationEnabled by viewModel.followLocation.collectAsState()
    val pois by viewModel.pois.collectAsState()

    Surface(
        modifier = modifier.fillMaxSize()
    ) {
        OSMMap(
            initialMapCenter = viewModel.initialMapCenter,
            locationProvider = locationProvider,
            onMapCenterChanged = { center -> viewModel.mapCenter.value = center},
            onPOIClicked = { poi -> viewModel.onPoiClicked(poi)},

            isMyLocationEnabled = isMyLocationEnabled,
            isFollowLocationEnabled = isFollowLocationEnabled,
            route = route,
            pois = pois
        )
        Column(
            modifier = Modifier
                .padding(
                    top = 12.dp,
                    bottom = 12.dp,
                    start = 12.dp
                )
        ) {
            Button(
                onClick =
                {
                    viewModel.startRoute()
                },
                modifier = Modifier.width(150.dp),
            ){
                Text("Test Route")
            }
            if(routeActive){
                Button(
                    onClick =
                    {
                        viewModel.stopRoute()
                    },
                    modifier = Modifier.width(150.dp),
                ) {
                    Text("Stop Route")
                }
            }
        }
    }
}