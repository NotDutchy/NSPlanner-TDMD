package com.example.nsplanner.ui.components

import android.util.Log
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import com.example.nsplanner.domain.entities.Poi
import com.example.nsplanner.domain.managers.RouteManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.osmdroid.api.IGeoPoint
import org.osmdroid.events.MapListener
import org.osmdroid.events.ScrollEvent
import org.osmdroid.events.ZoomEvent
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.ItemizedIconOverlay
import org.osmdroid.views.overlay.OverlayItem
import org.osmdroid.views.overlay.Polyline
import org.osmdroid.views.overlay.mylocation.IMyLocationProvider
import org.osmdroid.views.overlay.mylocation.MyLocationNewOverlay

@Composable
fun OSMMap(
    initialMapCenter: IGeoPoint,
    pois: List<Poi> = listOf(),
    route: List<GeoPoint> = listOf(),
    isMyLocationEnabled: Boolean = true,
    isFollowLocationEnabled: Boolean = false,
    locationProvider: IMyLocationProvider,
    onMapCenterChanged: (IGeoPoint) -> Unit,
    onPOIClicked: (Poi) -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current

    // We need to create the mapView outside the AndroidView factory, otherwise
    // it cannot be hooked the the lifecycle (OSNDroid requires us to call onPause
    // and onResume at the right time
    val mapView = remember { MapView(context) }
    mapView.setMultiTouchControls(true)

    val locationOverlay = remember(mapView) {
        MyLocationNewOverlay(locationProvider, mapView)
    }

    // Make sure we call the latest passed onPOIClicked from onItemSingleTapUp.
    // If we don't use rememberUpdatedState then onItemSingleTapUp would call
    // the onPOIClicked lambda that was passed at the moment of the creation of
    // the poiOverlay
    val updatedOnPOIClicked by rememberUpdatedState(onPOIClicked)

    val poiOverlay = remember {
        val listener = object : ItemizedIconOverlay.OnItemGestureListener<POIOverlayItem> {
            override fun onItemSingleTapUp(index: Int, item: POIOverlayItem?): Boolean {
                println("onItemSingleTapUp")
                item?.poi?.let { updatedOnPOIClicked.invoke(item.poi) }
                return true // Handled
            }

            override fun onItemLongPress(index: Int, item: POIOverlayItem?): Boolean {
                println("onItemLongPress")
                return false // Not handled
            }

        }
        // Unfortunately it must be a mutable list
        ItemizedIconOverlay(context, mutableListOf<POIOverlayItem>(), listener)
    }

    var routeOverlay = remember {
        Polyline()
    }

    AndroidView(
        modifier = modifier.fillMaxSize(),
        factory = { mapView.apply {
            minZoomLevel = 5.0 // How much can we zoom out
            maxZoomLevel = 20.0 // How much can we zoom in
            isTilesScaledToDpi = true // This makes the labels more readable

            controller.setCenter(initialMapCenter)
            controller.setZoom(17.0)

            mapView.overlays.add(routeOverlay)
            mapView.overlays.add(poiOverlay)
            mapView.overlays.add(locationOverlay)

            val listener = object : MapListener {
                override fun onScroll(event: ScrollEvent?): Boolean {
                    mapView.mapCenter?.let {
                        onMapCenterChanged(it)
                    }
                    return true
                }

                override fun onZoom(event: ZoomEvent?): Boolean {
                    mapView.mapCenter?.let {
                        onMapCenterChanged(it)
                    }
                    return true
                }

            }
            mapView.addMapListener(listener)
        } },
        update = {
            // Note: Update lambda runs on every state change of the composable, that is why
            //       we check the state of the overlay before actually applying changes
            if (isMyLocationEnabled != locationOverlay.isMyLocationEnabled) {
                if (isMyLocationEnabled) {
                    locationOverlay.enableMyLocation()
                } else {
                    locationOverlay.disableMyLocation()
                }
            }

            if (isFollowLocationEnabled != locationOverlay.isFollowLocationEnabled) {
                if (isFollowLocationEnabled) {
                    locationOverlay.enableFollowLocation()
                } else {
                    locationOverlay.disableFollowLocation()
                }
            }
        }
    )

    // Bind lifecycle to the mapView to call onPause and onResume on the mapView
    MapLifecycle(mapView)

    // Runs a side effect every time pois has been changed (i.e. is a new list)
    // We don't do this in the update lambda because there is no cheap way to
    // detect changes of the overlay content
    LaunchedEffect(pois) {
        poiOverlay.removeAllItems()
        poiOverlay.addItems(
            pois.map { POIOverlayItem(it) }
        )
        mapView.invalidate() // Ensures the map is updated on screen
    }

    // Runs a side effect every time route has been changed (i.e. is a new list)
    LaunchedEffect(route) {
        if(route.isEmpty()){
            mapView.overlays.clear()
            mapView.overlays.add(poiOverlay)
            mapView.overlays.add(locationOverlay)
            return@LaunchedEffect
        }

        CoroutineScope(Dispatchers.IO).launch{
            val success = RouteManager.drawRoute(route)
            if(!success){
                return@launch
            }
            mapView.overlays.clear()
            mapView.overlays.add(poiOverlay)
            mapView.overlays.add(locationOverlay)
            mapView.overlays.add(RouteManager.currentRoute)
            mapView.invalidate()
        }// Ensures the map is updated on screen
    }
}

/**
 * Registers lifecycle observers to the local [MapView].
 */
@Composable
private fun MapLifecycle(mapView: MapView) {
    val lifecycle = LocalLifecycleOwner.current.lifecycle

    // Runs a side effect every time mapView changes and handels clean up in onDispose
    DisposableEffect(mapView) {
        val mapLifecycleObserver = mapView.lifecycleObserver()

        lifecycle.addObserver(mapLifecycleObserver)

        onDispose {
            lifecycle.removeObserver(mapLifecycleObserver)
        }
    }
}

private fun MapView.lifecycleObserver() = LifecycleEventObserver { _, event ->
    when (event) {
        Lifecycle.Event.ON_RESUME -> this.onResume()
        Lifecycle.Event.ON_PAUSE -> this.onPause()
        else -> {}
    }
}

private class POIOverlayItem(
    val poi: Poi,
): OverlayItem(poi.name, null, GeoPoint(poi.location.latitude, poi.location.longitude))