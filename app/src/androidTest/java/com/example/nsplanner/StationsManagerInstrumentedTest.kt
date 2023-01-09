package com.example.nsplanner


import androidx.test.core.app.ApplicationProvider
import com.example.nsplanner.domain.managers.StationManager
import org.junit.Test
import junit.framework.Assert.assertEquals

class StationsManagerInstrumentedTest {

    @Test
    fun initTest(){
        val application = ApplicationProvider.getApplicationContext<StationsloopApplication>()

        val result1 = StationManager.init(application.assets.open("stations.json").bufferedReader().use{ it.readText() }, emptyList())
        assertEquals(result1, true)
    }

    @Test
    fun initTestUnHappy(){
        val result2 = StationManager.init("rururururu", emptyList())
        assertEquals(result2, false)
    }
}