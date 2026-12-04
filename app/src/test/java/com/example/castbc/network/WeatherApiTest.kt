package com.example.castbc.network

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class WeatherApiTest {

    @Test
    fun parseWeather_readsCurrentAndDailyValues() {
        val body = """
            {"current":{"temperature_2m":5.0,"wind_speed_10m":5.8,"surface_pressure":987.2},
             "daily":{"sunrise":["2026-12-03T07:49"],"sunset":["2026-12-03T16:14"]}}
        """.trimIndent()
        assertEquals(
            WeatherInfo(5.0, 5.8, 987.2, "2026-12-03T07:49", "2026-12-03T16:14"),
            WeatherApi.parseWeather(body)
        )
    }

    @Test
    fun buildUrl_includesCoordinatesAndFields() {
        val url = WeatherApi.buildUrl(49.357, -123.013)
        assertTrue(url.contains("latitude=49.357"))
        assertTrue(url.contains("longitude=-123.013"))
        assertTrue(url.contains("temperature_2m"))
    }
}
