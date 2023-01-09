package com.example.nsplanner.domain.entities

import org.junit.Test
import junit.framework.Assert.assertEquals

class EntitiesTest {

    @Test
    fun createDepartureTest(){
        val routeStationsTest = arrayListOf(
            RouteStation("testName", "testCode"),
            RouteStation("nameTest", "codeTest")
        )

        val departure = Departure(
            direction = "testDirection",
            name = "testName",
            departureTime = "testTime",
            track = "testTrack",
            cancelled = true,
            routeStations = routeStationsTest.toList(),
            trainCategory = "testCat",
            departureStatus = "testStatus"
        )

        assertEquals(departure.direction, "testDirection")
        assertEquals(departure.name, "testName")
        assertEquals(departure.departureTime, "testTime")
        assertEquals(departure.track, "testTrack")
        assertEquals(departure.cancelled, true)
        assertEquals(departure.routeStations.size, 2)
        assertEquals(departure.trainCategory, "testCat")
        assertEquals(departure.departureStatus, "testStatus")

        routeStationsTest.add(RouteStation("testNagfgdme", "testCadadode"))
        routeStationsTest.add(RouteStation("testadxName", "testCoadadde"))
        routeStationsTest.add(RouteStation("testNadcaawme", "testCodade"))

        val departureTwo = Departure(
            direction = "Direction",
            name = "Name",
            departureTime = "Time",
            track = "Track",
            cancelled = false,
            routeStations = routeStationsTest.toList(),
            trainCategory = "Cat",
            departureStatus = "Status"
        )

        assertEquals(departureTwo.direction, "Direction")
        assertEquals(departureTwo.name, "Name")
        assertEquals(departureTwo.departureTime, "Time")
        assertEquals(departureTwo.track, "Track")
        assertEquals(departureTwo.cancelled, false)
        assertEquals(departureTwo.routeStations.size, 5)
        assertEquals(departureTwo.trainCategory, "Cat")
        assertEquals(departureTwo.departureStatus, "Status")
    }

    @Test
    fun createLocationTest(){
        val location = Location(
            latitude = 12.78,
            longitude = 33.99,
        )

        assertEquals(location.latitude, 12.78)
        assertEquals(location.longitude, 33.99)

        val locationTwo = Location(
            latitude = 157672.78,
            longitude = 57678.564,
        )

        assertEquals(locationTwo.latitude, 157672.78)
        assertEquals(locationTwo.longitude, 57678.564)
    }

    @Test
    fun createPoiTest(){
        val poi = Poi(
            id = "testId",
            name = "testName",
            location = Location(
                latitude = 12.78,
                longitude = 33.99,
            )
        )

        assertEquals(poi.id, "testId")
        assertEquals(poi.name, "testName")
        assertEquals(poi.location.latitude, 12.78)
        assertEquals(poi.location.longitude, 33.99)

        val poiTwo = Poi(
            id = "Id",
            name = "Name",
            location = Location(
                latitude = 12.73338,
                longitude = 31123.99,
            )
        )

        assertEquals(poiTwo.id, "Id")
        assertEquals(poiTwo.name, "Name")
        assertEquals(poiTwo.location.latitude, 12.73338)
        assertEquals(poiTwo.location.longitude, 31123.99)
    }

    @Test
    fun createRouteStationTest(){
        val routeStation = RouteStation(
            name = "testName",
            code = "testCode"
        )

        assertEquals(routeStation.name, "testName")
        assertEquals(routeStation.code, "testCode")

        val routeStationTwo = RouteStation(
            name = "testNaEfesthme",
            code = "testC3RFYFTYDRTode"
        )

        assertEquals(routeStationTwo.name, "testNaEfesthme")
        assertEquals(routeStationTwo.code, "testC3RFYFTYDRTode")
    }

    @Test
    fun createStationTest() {
        val station = Station(
            poi = Poi("ZWD", "Test", Location(65.30, 39.40)),
            distance = 30.0
        )

        assertEquals(station.poi, Poi("ZWD", "Test", Location(65.30, 39.40)))
        assertEquals(station.distance, 30.0)
    }
}