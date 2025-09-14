package com.aidl.test2

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WeatherViewModel @Inject constructor(private val weatherRepository: WeatherRepository) :
    ViewModel() {
    private val _state = MutableStateFlow<Current?>(null)
    val state: StateFlow<Current?> get() = _state


    fun getWeatherDetails(latitude: Double, longitude: Double) {
        viewModelScope.launch {
            val current = weatherRepository.getWeather(latitude = latitude, longitude = longitude).current
            Log.d("Dharmendra:", "getWeatherDetails: $current")
        }
    }
}