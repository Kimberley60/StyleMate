package com.kimberley.stylemate.data

import retrofit2.http.GET
import retrofit2.http.Query

// Weather response model
data class WeatherResponse(
    val main: Main,
    val weather: List<WeatherInfo>
)

data class Main(
    val temp: Double
)

data class WeatherInfo(
    val main: String,
    val description: String,
    val icon: String
)

interface WeatherApiService {
    @GET("data/2.5/weather")
    suspend fun getWeather(
        @Query("q") city: String,
        @Query("appid") apiKey: String,
        @Query("units") units: String = "metric"
    ): WeatherResponse
}
