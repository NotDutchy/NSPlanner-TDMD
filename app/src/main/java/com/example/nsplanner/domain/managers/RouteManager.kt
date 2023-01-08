package com.example.nsplanner.domain.managers

import com.example.nsplanner.domain.entities.Poi
import com.example.nsplanner.ui.viewmodels.MapViewModel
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
    lateinit var vm: MapViewModel
    var km = 0
    var time = "0:00"

    fun drawRoute(route: List<GeoPoint>) : Boolean{
        if(route.isEmpty()) return false

        val roadOverlay = Polyline()
        roadManager.addRequestOption("vehicle=foot")
        val road = roadManager.getRoad(route as ArrayList<GeoPoint>)
        if(road.mStatus != Road.STATUS_OK) return false
        for(point in RoadManager.buildRoadOverlay(road).points)
            roadOverlay.addPoint(point)
        currentRoute = roadOverlay
        km = road.mLength.toInt()
        var minutes = road.mDuration / 60
        val hours = (minutes/60)
        minutes = (minutes % 60)
        if(minutes < 10)
            time = "${hours.toInt()}:0${minutes.toInt()}"
        else
            time = "${hours.toInt()}:${minutes.toInt()}"
        return true
    }
}