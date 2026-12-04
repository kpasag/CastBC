package com.example.castbc.ui.routes

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.castbc.data.Spot
import com.example.castbc.network.FishObservationApi
import com.example.castbc.network.WeatherApi
import com.example.castbc.network.WeatherInfo
import com.example.castbc.ui.screens.SpotDetailScreen

private const val TAG = "*** SpotDetailRoute"

@Composable
fun SpotDetailRoute(spot: Spot?, onToggleFavourite: (Spot) -> Unit, onLogCatch: (Int) -> Unit) {
    var weather by remember { mutableStateOf<WeatherInfo?>(null) }
    var isWeatherLoading by remember { mutableStateOf(false) }
    var weatherError by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(spot?.id) {
        if (spot == null) {
            return@LaunchedEffect
        }
        Log.d(TAG, "loading weather for ${spot.name}")
        isWeatherLoading = true
        weatherError = null
        try {
            weather = WeatherApi.fetchWeather(spot.latitude, spot.longitude)
            Log.d(TAG, "weather loaded: $weather")
        } catch (e: Exception) {
            weatherError = "Could not load the weather. Check your connection."
            Log.e(TAG, "weather failed", e)
        } finally {
            isWeatherLoading = false
        }
    }

    var recordedSpecies by remember { mutableStateOf<List<String>>(emptyList()) }
    var isSpeciesLoading by remember { mutableStateOf(false) }
    var speciesError by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(spot?.id) {
        if (spot == null || spot.gazettedName.isBlank()) {
            return@LaunchedEffect
        }
        isSpeciesLoading = true
        speciesError = null
        try {
            val observations = FishObservationApi.fetchObservations(spot.gazettedName)
            val nearby = FishObservationApi.nearby(observations, spot.latitude, spot.longitude)
            Log.d(TAG, "${observations.size} observations named ${spot.gazettedName}, ${nearby.size} nearby")
            recordedSpecies = FishObservationApi.distinctSpecies(nearby)
        } catch (e: Exception) {
            speciesError = "Could not load fish records. Check your connection."
            Log.e(TAG, "fish observations failed", e)
        } finally {
            isSpeciesLoading = false
        }
    }

    SpotDetailScreen(
        spot = spot,
        weather = weather,
        isWeatherLoading = isWeatherLoading,
        weatherError = weatherError,
        recordedSpecies = recordedSpecies,
        isSpeciesLoading = isSpeciesLoading,
        speciesError = speciesError,
        onToggleFavourite = { spot?.let(onToggleFavourite) },
        onLogCatch = { spot?.let { onLogCatch(it.id) } }
    )
}
