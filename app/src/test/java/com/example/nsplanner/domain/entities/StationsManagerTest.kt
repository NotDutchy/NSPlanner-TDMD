package com.example.nsplanner.domain.entities

import com.example.nsplanner.domain.managers.StationManager.init
import org.junit.Assert.assertEquals
import org.junit.Test

class StationsManagerTest {
    @Test
    fun initTestUnHappy(){
        val result1 = init("$%rururururu")
        assertEquals(result1, false)

        val result2 = init("{}test")
        assertEquals(result2, false)

        val result3 = init("{\"stations\":[{\"Station\":\"LageZwaluwe\",\"Code\":\"ZLW\",\"Lat\":51.6911125183105,\"Lon\":4.66305541992188,\"Straat\":\"WestelijkeParallelweg\",\"Huisnummer\":\"11\",\"Postcode\":\"4765SK\",\"Plaats\":\"ZevenbergschenHoek\",\"Land\":\"Netherlands\"}]}")
        assertEquals(result3, false)

        val result4 = init("rira")
        assertEquals(result4, false)
    }
}