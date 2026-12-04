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

@Composable
fun RecordedSpeciesCard(species: List<String>, isLoading: Boolean, errorMessage: String?) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Species recorded here", style = MaterialTheme.typography.titleMedium)
            Text("From BC fish observation records", style = MaterialTheme.typography.bodySmall)
            when {
                isLoading -> CircularProgressIndicator(modifier = Modifier.padding(top = 8.dp))
                errorMessage != null -> Text(errorMessage, color = MaterialTheme.colorScheme.error)
                species.isEmpty() -> Text("No records for this spot")
                else -> species.forEach { Text(it) }
            }
        }
    }
}
