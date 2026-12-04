package com.example.castbc.network

data class WeatherInfo(
    val temperatureC: Double,
    val windSpeedKmh: Double,
    val pressureHpa: Double,
    val sunrise: String,
    val sunset: String
)
