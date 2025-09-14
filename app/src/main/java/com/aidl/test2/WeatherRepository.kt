package com.aidl.test2

import javax.inject.Inject

class WeatherRepository @Inject constructor(private val remoteAPI: RemoteAPI) {

    suspend fun getWeather(latitude:Double, longitude:Double): FilterCurrentData {
        return remoteAPI.fetchWeather(latitude = latitude, longitude = longitude)
    }
}