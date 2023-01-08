package com.example.nsplanner.domain.managers

import android.util.Log
import com.example.nsplanner.domain.entities.Location
import com.example.nsplanner.domain.entities.Poi
import org.json.JSONObject
import java.io.FileNotFoundException

object StationManager {

    val stations = arrayListOf<Poi>()
    private val names = arrayListOf<String>()

    fun init(json: String): Boolean{
        val obj: JSONObject?

        try{
            obj = JSONObject(json)
            val routes = obj.getJSONArray("stations")
            (0 until routes.length()).forEach{
                val route = routes.getJSONObject(it)
                if(route?.getString("Land") == "Netherlands"){
                    val name = route.getString("Station")
                    if(!names.contains(name)){
                        val location = Location(route.getDouble("Lat"), route.getDouble("Lon"))
                        val poi = Poi(
                            id = route.getString("Code"),
                            name = name,
                            location = location
                        )
                        stations.add(poi)
                        names.add(name)
                    }
                }
            }
        }catch (ex: Exception){
            return false
        }


        stations.sortBy { it.name }
        return true
    }
}