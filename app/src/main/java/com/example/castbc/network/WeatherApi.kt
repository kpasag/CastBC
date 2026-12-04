package com.example.castbc.network

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL

object WeatherApi {
    private const val BASE_URL = "https://api.open-meteo.com/v1/forecast"
    private const val TIMEOUT_MILLIS = 10_000

    fun buildUrl(latitude: Double, longitude: Double): String {
        return "$BASE_URL?latitude=$latitude&longitude=$longitude" +
                "&current=temperature_2m,wind_speed_10m,surface_pressure" +
                "&daily=sunrise,sunset&timezone=America%2FVancouver&forecast_days=1"
    }

    suspend fun fetchWeather(latitude: Double, longitude: Double): WeatherInfo = withContext(Dispatchers.IO) {
        val connection = URL(buildUrl(latitude, longitude)).openConnection() as HttpURLConnection
        try {
            connection.requestMethod = "GET"
            connection.connectTimeout = TIMEOUT_MILLIS
            connection.readTimeout = TIMEOUT_MILLIS
            if (connection.responseCode != HttpURLConnection.HTTP_OK) {
                throw IOException("HTTP ${connection.responseCode}")
            }
            val body = connection.inputStream.bufferedReader().use { it.readText() }
            parseWeather(body)
        } finally {
            connection.disconnect()
        }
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
