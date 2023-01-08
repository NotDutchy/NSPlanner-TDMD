package com.example.nsplanner.datasources.network

import com.example.nsplanner.datasources.model.DepartureResponseApiModel
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.Path
import retrofit2.http.Query

interface DepartureInfoApiService {
    @Headers("Ocp-Apim-Subscription-Key: c5634527ee324800b994aa8e3d1141f8")
    @GET("departures?")
    suspend fun getSpecificStationDepartures(@Query("station") station: String): Response<DepartureResponseApiModel>
}