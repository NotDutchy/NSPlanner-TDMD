package nl.avans.nsplanner.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.Button
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import nl.avans.nsplanner.di.MapViewModelFactory
import nl.avans.nsplanner.data.datasources.entities.Location
import nl.avans.nsplanner.data.datasources.entities.Poi
import nl.avans.nsplanner.ui.components.OSMMap
import nl.avans.nsplanner.ui.viewmodels.MapViewModel

@Composable
fun OSMMapScreen(
    viewModel: MapViewModel = viewModel(
        factory = MapViewModelFactory(LocalContext.current)
    ),
    modifier: Modifier = Modifier,
) {
    // Note: See notes in MapViewModel
    // val context = LocalContext.current
    // val locationProvider = remember { GpsMyLocationProvider(context) }

    val locationProvider = remember { viewModel.locationProvider }

    // TODO: Move both to MapViewModel!!!
    var isMyLocationEnabled by remember { mutableStateOf(true) }
    var isFollowLocationEnabled by remember { mutableStateOf(false) }

    val mapCenter by viewModel.mapCenter.collectAsState()
    val pois by viewModel.pois.collectAsState()

    val isTrackingRoute by viewModel.isTrackingRoute.collectAsState()
    val route by viewModel.route.collectAsState()

    Surface(
        modifier = modifier
            .fillMaxSize()
    ) {
        OSMMap(
            isMyLocationEnabled = isMyLocationEnabled,
            isFollowLocationEnabled = isFollowLocationEnabled,
            locationProvider = locationProvider,

            initialMapCenter = viewModel.initialMapCenter,
            onMapCenterChanged = { center -> viewModel.mapCenter.value = center },

            pois = pois,
            onPOIClicked = { poi ->
                viewModel.removePoi(poi)
            },

            route = route,
        )
        Column(
            modifier = Modifier
                .padding(
                    top = 40.dp,
                    start = 12.dp,
                    end = 12.dp,
                    bottom = 12.dp,
                )
        ) {
            Button(
                onClick =
                {
                    isMyLocationEnabled = !isMyLocationEnabled
                    if (isTrackingRoute) viewModel.stopTrackRoute()
                },
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(if (isMyLocationEnabled) "Disable GPS" else "Enable GPS")
            }

            if (isMyLocationEnabled) {
                Button(
                    onClick =
                    {
                        isFollowLocationEnabled = !isFollowLocationEnabled
                    },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(if (isFollowLocationEnabled) "Unfollow GPS" else "Follow GPS")
                }

                Button(
                    onClick = {
                        if (isTrackingRoute)
                            viewModel.stopTrackRoute()
                        else
                            viewModel.startTrackRoute()
                              },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(if (isTrackingRoute) "Remove route" else "Track route")
                }
            }
            Button(
                onClick =
                {
                    val location = Location(
                        latitude = mapCenter.latitude,
                        longitude = mapCenter.longitude,
                    )
                    viewModel.addPoi(
                        Poi(
                            name = location.toString(),
                            location = location
                        )
                    )
                },
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Add POI in center")
            }
        }
    }
}