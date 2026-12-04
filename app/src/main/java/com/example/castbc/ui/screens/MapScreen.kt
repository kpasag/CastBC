package com.example.castbc.ui.screens

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.castbc.data.Spot
import com.example.castbc.data.WaterType
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker

private const val LOWER_MAINLAND_LATITUDE = 49.25
private const val LOWER_MAINLAND_LONGITUDE = -122.75
private const val START_ZOOM = 9.8
private const val MAP_USER_AGENT = "CastBC/1.0 (student project)"
private const val MAP_ATTRIBUTION = "© OpenStreetMap contributors"

private fun markerColour(waterType: WaterType): Long = when (waterType) {
    WaterType.FRESH -> 0xFF2E7D32
    WaterType.TIDAL -> 0xFF1565C0
    WaterType.BOUNDARY -> 0xFF6A1B9A
}

@Composable
fun MapScreen(spots: List<Spot>, onSpotClick: (Int) -> Unit) {
    Log.d("*** MapScreen", "composed, ${spots.size} markers")
    val context = LocalContext.current

    val mapView = remember {
        Configuration.getInstance().userAgentValue = MAP_USER_AGENT
        MapView(context).apply {
            setTileSource(TileSourceFactory.MAPNIK)
            setMultiTouchControls(true)
            controller.setZoom(START_ZOOM)
            controller.setCenter(GeoPoint(LOWER_MAINLAND_LATITUDE, LOWER_MAINLAND_LONGITUDE))
        }
    }

    DisposableEffect(mapView) {
        mapView.onResume()
        onDispose {
            mapView.onPause()
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        AndroidView(
            factory = { mapView },
            modifier = Modifier.fillMaxSize(),
            update = { view ->
                view.overlays.removeAll { it is Marker }
                spots.forEach { spot ->
                    val marker = Marker(view)
                    marker.position = GeoPoint(spot.latitude, spot.longitude)
                    marker.title = spot.name
                    marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
                    marker.icon = marker.icon?.constantState?.newDrawable()?.mutate()?.apply {
                        setTint(markerColour(spot.waterType).toInt())
                    }
                    marker.setOnMarkerClickListener { _, _ ->
                        onSpotClick(spot.id)
                        true
                    }
                    view.overlays.add(marker)
                }
                view.invalidate()
            }
        )
        MapLegend(modifier = Modifier.align(Alignment.TopStart).padding(12.dp))
        Text(
            MAP_ATTRIBUTION,
            style = MaterialTheme.typography.labelSmall,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .background(Color.White.copy(alpha = 0.8f))
                .padding(horizontal = 6.dp, vertical = 2.dp)
        )
    }
}

@Composable
private fun MapLegend(modifier: Modifier = Modifier) {
    Surface(modifier = modifier, shape = MaterialTheme.shapes.medium, tonalElevation = 4.dp, shadowElevation = 4.dp) {
        Column(modifier = Modifier.padding(8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text("Tap a marker to open the spot", style = MaterialTheme.typography.labelMedium)
            WaterType.entries.forEach { waterType ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .background(Color(markerColour(waterType)), CircleShape)
                    )
                    Text(waterType.label, style = MaterialTheme.typography.labelMedium, modifier = Modifier.padding(start = 6.dp))
                }
            }
        }
    }
}
