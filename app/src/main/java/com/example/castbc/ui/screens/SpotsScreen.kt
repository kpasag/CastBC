package com.example.castbc.ui.screens

import android.util.Log
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import com.example.castbc.logic.SpotFilter
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.castbc.data.Spot
import com.example.castbc.ui.components.SearchField
import com.example.castbc.ui.components.SpotCard

@Composable
fun SpotsScreen(
    spots: List<Spot>,
    onSpotClick: (Int) -> Unit,
    onSpotLongClick: (Spot) -> Unit = {}
) {
    Log.d("*** SpotsScreen", "composed, ${spots.size} spots")
    var query by remember { mutableStateOf("") }
    var selectedFilters by remember { mutableStateOf(setOf<SpotFilter>()) }
    val filteredSpots = spots.filter {
        it.name.contains(query, ignoreCase = true) && SpotFilter.matches(it, selectedFilters)
    }

    Column(modifier = Modifier.fillMaxSize()) {
        SearchField(
            query = query,
            onQueryChange = {query = it})
        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            SpotFilter.entries.forEach { filter ->
                FilterChip(
                    selected = filter in selectedFilters,
                    onClick = {
                        selectedFilters = if (filter in selectedFilters) selectedFilters - filter else selectedFilters + filter
                    },
                    label = { Text(filter.label) }
                )
            }
        }
        Text(
            "Tap a spot for details. Long press to add or remove a favourite.",
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
        )
        if (filteredSpots.isEmpty()) {
            Text("No spots match your search.", modifier = Modifier.padding(16.dp))
        }
        LazyColumn {
            items(filteredSpots, key = { it.id }) { spot ->
                SpotCard(
                    spot = spot,
                    onClick = { onSpotClick(spot.id) },
                    onLongClick = { onSpotLongClick(spot) }
                )
            }
        }
    }
}
