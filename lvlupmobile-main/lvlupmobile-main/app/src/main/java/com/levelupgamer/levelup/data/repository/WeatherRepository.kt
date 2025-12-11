package com.levelupgamer.levelup.data.repository

import com.levelupgamer.levelup.data.remote.RetrofitClient
import com.levelupgamer.levelup.model.WeatherResponse

class WeatherRepository {
    private val api = RetrofitClient.weatherApi

    suspend fun getWeather(lat: Double, lon: Double): WeatherResponse {
        return api.getWeather(lat, lon)
    }
}
