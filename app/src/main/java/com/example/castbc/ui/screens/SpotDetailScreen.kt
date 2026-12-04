package com.example.castbc.ui.screens

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.castbc.data.Spot
import com.example.castbc.network.WeatherInfo
import com.example.castbc.ui.components.LicenceCard
import com.example.castbc.ui.components.RecordedSpeciesCard
import com.example.castbc.ui.components.WeatherCard

@Composable
fun SpotDetailScreen(
    spot: Spot?,
    weather: WeatherInfo? = null,
    isWeatherLoading: Boolean = false,
    weatherError: String? = null,
    recordedSpecies: List<String> = emptyList(),
    isSpeciesLoading: Boolean = false,
    speciesError: String? = null,
    onToggleFavourite: () -> Unit = {},
    onLogCatch: () -> Unit = {}
) {
    Log.d("*** SpotDetailScreen", "composed, spot = ${spot?.id}")

    if (spot == null) {
        Text("Spot not found", modifier = Modifier.padding(16.dp))
        return
    }

    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(spot.name, style = MaterialTheme.typography.headlineSmall, modifier = Modifier.weight(1f))
            IconButton(onClick = onToggleFavourite) {
                Icon(
                    Icons.Filled.Star,
                    contentDescription = if (spot.isFavourite) "Remove favourite" else "Add favourite",
                    tint = if (spot.isFavourite) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.outlineVariant
                )
            }
        }
        Text(spot.waterType.label, color = MaterialTheme.colorScheme.primary)
        Button(onClick = onLogCatch, modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
            Text("Log a catch here")
        }
        LicenceCard(waterType = spot.waterType, boundaryNote = spot.boundaryNote)
        WeatherCard(weather = weather, isLoading = isWeatherLoading, errorMessage = weatherError)
        DetailRow(label = "Common species", value = spot.commonSpecies)
        RecordedSpeciesCard(species = recordedSpecies, isLoading = isSpeciesLoading, errorMessage = speciesError)
        DetailRow(label = "Best seasons", value = spot.bestSeasons)
        DetailRow(label = "Best time of day", value = spot.bestTimeOfDay)
        DetailRow(label = "Stocked", value = if (spot.isStocked) "Yes" else "No")
        DetailRow(label = "Tips", value = spot.tips)
        if (spot.officialLink.isNotBlank()) {
            DetailRow(label = "Official regulations", value = spot.officialLink)
        }
    }
}

@Composable
private fun DetailRow(label: String, value: String) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(label, style = MaterialTheme.typography.labelLarge)
        Text(value, style = MaterialTheme.typography.bodyMedium)
    }
}
