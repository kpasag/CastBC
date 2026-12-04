package com.example.castbc.network

object WeatherApi {
    private const val BASE_URL = "https://api.open-meteo.com/v1/forecast"

    fun buildUrl(latitude: Double, longitude: Double): String {
        return "$BASE_URL?latitude=$latitude&longitude=$longitude" +
                "&current=temperature_2m,wind_speed_10m,surface_pressure" +
                "&daily=sunrise,sunset&timezone=America%2FVancouver&forecast_days=1"
    }

    // ===== TODO (you) 7: suspend fun fetchWeather(latitude: Double, longitude: Double): WeatherInfo =====
}
