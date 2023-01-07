package com.example.nsplanner.datasources.network

import com.example.nsplanner.datasources.model.DepartureApiModel
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface DepartureInfoApiService {
    @GET("departures?station={station}")
    suspend fun getSpecificStationDepartures(@Path("station") station: String): Response<DepartureApiModel>
}