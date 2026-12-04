package com.example.castbc.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.castbc.logic.BiteWindowCalculator
import com.example.castbc.network.WeatherInfo

@Composable
fun WeatherCard(weather: WeatherInfo?, isLoading: Boolean, errorMessage: String?) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Weather now", style = MaterialTheme.typography.titleMedium)
            when {
                isLoading -> CircularProgressIndicator(modifier = Modifier.padding(top = 8.dp))
                errorMessage != null -> Text(errorMessage, color = MaterialTheme.colorScheme.error)
                weather != null -> {
                    Text("Temperature: ${weather.temperatureC} °C")
                    Text("Wind: ${weather.windSpeedKmh} km/h")
                    Text("Pressure: ${weather.pressureHpa} hPa")
                    Text("Sunrise: ${weather.sunrise.substringAfter("T")}")
                    Text("Sunset: ${weather.sunset.substringAfter("T")}")
                    Text(
                        "Best bite windows today",
                        style = MaterialTheme.typography.titleSmall,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                    BiteWindowCalculator.windowsFor(weather.sunrise, weather.sunset).forEach { window ->
                        Text("${window.label}: ${window.start} to ${window.end}")
                    }
                }
                else -> Text("No weather data")
            }
        }
    }
}
