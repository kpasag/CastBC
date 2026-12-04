package com.example.castbc.network

import org.json.JSONObject

object WeatherApi {
    private const val BASE_URL = "https://api.open-meteo.com/v1/forecast"

    fun buildUrl(latitude: Double, longitude: Double): String {
        return "$BASE_URL?latitude=$latitude&longitude=$longitude" +
                "&current=temperature_2m,wind_speed_10m,surface_pressure" +
                "&daily=sunrise,sunset&timezone=America%2FVancouver&forecast_days=1"
    }

    suspend fun fetchWeather(latitude: Double, longitude: Double): WeatherInfo {
        val body = NetworkClient.getText(buildUrl(latitude, longitude))
        return parseWeather(body)
    }

    fun parseWeather(body: String): WeatherInfo {
        val json = JSONObject(body)
        val current = json.getJSONObject("current")
        val daily = json.getJSONObject("daily")
        return WeatherInfo(
            temperatureC = current.getDouble("temperature_2m"),
            windSpeedKmh = current.getDouble("wind_speed_10m"),
            pressureHpa = current.getDouble("surface_pressure"),
            sunrise = daily.getJSONArray("sunrise").getString(0),
            sunset = daily.getJSONArray("sunset").getString(0)
        )
    }
}
