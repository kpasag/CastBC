package com.example.castbc.ui.screens

import android.util.Log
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
fun SpotsScreen(spots: List<Spot>, onSpotClick: (Int) -> Unit) {
    Log.d("*** SpotsScreen", "composed, ${spots.size} spots");
    var query by remember { mutableStateOf("") }
    val filteredSpots = spots.filter { it.name.contains(query, ignoreCase = true) }
    Column(modifier = Modifier.fillMaxSize()) {
        SearchField(
            query = query,
            onQueryChange = {query = it})
        LazyColumn {
            items(filteredSpots, key = { it.id }) { spot ->
                SpotCard(spot = spot, onClick = { onSpotClick(spot.id) })
            }
        }
    }
}