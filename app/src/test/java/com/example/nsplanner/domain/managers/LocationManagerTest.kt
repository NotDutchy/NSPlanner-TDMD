package com.example.nsplanner.domain.managers

import com.example.nsplanner.domain.entities.Location
import com.example.nsplanner.domain.entities.Poi
import org.junit.Test
import junit.framework.Assert.assertEquals

class LocationManagerTest {

    @Test
    fun calculateDistanceTest(){
        val poi = Poi("test", "testpoi", Location(50.79736392271522,5.004778733409921))
        val dist = LocationManager.calculateDistance(poi, test = true).toInt()
        assertEquals(dist, 0)

        val poiTwo = Poi("test2", "testPoi2", Location(50.813690491625515,5.029156571989461))
        val distTwo = LocationManager.calculateDistance(poiTwo, test = true).toInt()
        assertEquals(distTwo, 3)

        val poiThree = Poi("test3", "testPoi3", Location(52.86249745970948,7.931136889309073))
        val distThree = LocationManager.calculateDistance(poiThree, test = true).toInt()
        assertEquals(distThree, 396)

        val poiFour = Poi("test4", "testPoi4", Location(45.706179285330855,14.764545495765333))
        val distFour = LocationManager.calculateDistance(poiFour, test = true).toInt()
        assertEquals(distFour,  1206)
    }

    @Test
    fun getClosestStationsTest(){
        val stations = arrayListOf(
            Poi("testOne", "testOne", Location(51.6911125183105, 4.66305541992188)),
            Poi("testTwo", "testOne", Location(51.6911125182105, 3.66305541992188)),
            Poi("testThree", "testOne", Location(51.6911125183106, 4.66305541992188)),
            Poi("testFour", "testOne", Location(51.6911125183105, 4.66305541992187))
        )

        var closest = LocationManager.getClosestStations(stations)
        assertEquals(closest[0].id, "testOne")
        assertEquals(closest[1].id, "testFour")
        assertEquals(closest[2].id, "testThree")

        stations.add(Poi("testFive", "testOne", Location(50.79736392271522,5.004778733409921)))

        closest = LocationManager.getClosestStations(stations)
        assertEquals(closest[0].id, "testFive")
        assertEquals(closest[1].id, "testOne")
        assertEquals(closest[2].id, "testFour")

        stations.remove(stations[0])
        stations.remove(stations[2])

        closest = LocationManager.getClosestStations(stations)
        assertEquals(closest[0].id, "testFive")
        assertEquals(closest[1].id, "testThree")
        assertEquals(closest[2].id, "testTwo")
    }
}