package com.example.nsplanner.domain.managers

import com.example.nsplanner.domain.entities.Location
import com.example.nsplanner.domain.entities.Poi
import java.math.RoundingMode
import java.text.DecimalFormat
import kotlin.math.*
import android.location.Location as GPSLocation

object LocationManager {
    private const val _d2r = Math.PI / 180
    lateinit var lastLocation: GPSLocation

    fun calculateDistance(
        poi: Poi,
        testPoi: Poi = Poi("test", "testpoi", Location(50.79736392271522,5.004778733409921)),
        test: Boolean = false
    ): Double{
        val latPoi = poi.location.latitude
        val longPoi = poi.location.longitude

        val latUser: Double
        val longUser: Double

        if(test){
            latUser = testPoi.location.latitude
            longUser = testPoi.location.longitude
        }else {
            latUser = lastLocation.latitude
            longUser = lastLocation.longitude
        }

        val dlong = (longPoi - longUser) * _d2r
        val dlat = (latPoi - latUser) * _d2r

        val a = sin(dlat / 2.0).pow(2.0) + cos(longUser*_d2r) * cos(longPoi*_d2r) * sin(dlong / 2.0).pow(2.0)
        val b = 2 * atan2(sqrt(a), sqrt(1-a))
        return (6367 * b)
    }

    fun getClosestStations(stationsTest: ArrayList<Poi> = ArrayList()): ArrayList<Poi>{
        data class Station(
            val poi: Poi,
            val distance: Double
        )

        val stations = ArrayList<Station>()
        if(stationsTest.isEmpty()){
            for(station in StationManager.stations){
                stations.add(Station(station, calculateDistance(station)))
            }
        }else{
            for(station in stationsTest){
                stations.add(Station(station, calculateDistance(station, test = true)))
            }
        }

        stations.sortBy { it.distance }

        val threeStations = ArrayList<Poi>()
        threeStations.add(stations[0].poi)
        threeStations.add(stations[1].poi)
        threeStations.add(stations[2].poi)
        return threeStations
    }
}