package com.kimberley.stylemate.ui.screens.outfitgenerator


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kimberley.stylemate.data.RetrofitInstance
import com.kimberley.stylemate.data.WeatherResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class WeatherViewModel : ViewModel() {
    private val _weather = MutableStateFlow<WeatherResponse?>(null)
    val weather = _weather.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    fun fetchWeather(city: String, apiKey: String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val response = RetrofitInstance.api.getWeather(city, apiKey)
                _weather.value = response
                _error.value = null
            } catch (e: Exception) {
                e.printStackTrace()
                _error.value = "Could not fetch weather. Please check city name or connection."
            }
        }
    }
}
