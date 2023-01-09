package com.example.nsplanner.datasources.network

import com.example.nsplanner.datasources.model.DepartureResponseApiModel
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.Query

/* It's an interface that defines a function that takes a string as a parameter and returns a response
object that contains a departure response API model */
interface DepartureInfoApiService {
    @Headers("Ocp-Apim-Subscription-Key: c5634527ee324800b994aa8e3d1141f8")
    @GET("departures?")
    suspend fun getSpecificStationDepartures(@Query("station") station: String): Response<DepartureResponseApiModel>
}