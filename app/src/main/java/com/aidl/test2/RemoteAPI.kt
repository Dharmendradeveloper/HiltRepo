package com.aidl.test2

import retrofit2.http.GET
import retrofit2.http.Query

interface RemoteAPI {
    @GET("v1/forecast")
    suspend fun fetchWeather(
        @Query("latitude") latitude:Double,
        @Query("longitude") longitude:Double,
        @Query("hourly") hourly:String = "rain",
        @Query("current") current:String = "is_day"
    ): FilterCurrentData
}