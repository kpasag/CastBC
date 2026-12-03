package com.example.castbc.ui.screens

import android.util.Log
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.castbc.data.Spot
import com.example.castbc.ui.components.SpotCard

@Composable
fun SpotsScreen(spots: List<Spot>, onSpotClick: (Int) -> Unit) {
    Log.d("*** SpotsScreen", "composed, ${spots.size} spots");

    LazyColumn {
        items(spots, key = {it.id}) { spot ->
            SpotCard(spot = spot, onClick = { onSpotClick(spot.id)})
        }
    }
}