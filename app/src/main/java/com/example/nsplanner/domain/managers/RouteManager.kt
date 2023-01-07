package com.example.nsplanner.domain.managers

import com.example.nsplanner.domain.entities.Poi
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.osmdroid.bonuspack.routing.GraphHopperRoadManager
import org.osmdroid.bonuspack.routing.Road
import org.osmdroid.bonuspack.routing.RoadManager
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.overlay.Polyline
import java.util.ArrayList

object RouteManager {
    private val roadManager = GraphHopperRoadManager("8abe04d9-5833-4e35-b68d-dcca6040e494", false)
    var currentRoute = Polyline()

    fun drawRoute(route: List<GeoPoint>) : Boolean{
        if(route.isEmpty()) return false

        val roadOverlay = Polyline()
        roadManager.addRequestOption("vehicle=foot")
        val road = roadManager.getRoad(route as ArrayList<GeoPoint>)
        if(road.mStatus != Road.STATUS_OK) return false
        for(point in RoadManager.buildRoadOverlay(road).points)
            roadOverlay.addPoint(point)
        currentRoute = roadOverlay
        return true
    }
}