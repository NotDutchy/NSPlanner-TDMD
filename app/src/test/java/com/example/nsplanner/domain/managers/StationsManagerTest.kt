package com.example.nsplanner.domain.managers

import com.example.nsplanner.domain.managers.StationManager.init
import org.junit.Assert.assertEquals
import org.junit.Test

class StationsManagerTest {
    @Test
    fun initTestUnHappy(){
        val result1 = init("$%rururururu", emptyList())
        assertEquals(result1, false)

        val result2 = init("{}test",emptyList())
        assertEquals(result2, false)

        val result3 = init("{\"stations\":[{\"Station\":\"LageZwaluwe\",\"Code\":\"ZLW\",\"Lat\":51.6911125183105,\"Lon\":4.66305541992188,\"Straat\":\"WestelijkeParallelweg\",\"Huisnummer\":\"11\",\"Postcode\":\"4765SK\",\"Plaats\":\"ZevenbergschenHoek\",\"Land\":\"Netherlands\"}]}", emptyList())
        assertEquals(result3, false)

        val result4 = init("rira",emptyList())
        assertEquals(result4, false)
    }
}