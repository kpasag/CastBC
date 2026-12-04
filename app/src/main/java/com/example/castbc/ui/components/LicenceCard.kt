package com.example.castbc.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.castbc.data.WaterType
import com.example.castbc.logic.LicenceRules

@Composable
fun LicenceCard(waterType: WaterType, boundaryNote: String = "") {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Licence required", style = MaterialTheme.typography.titleMedium)
            LicenceRules.licencesFor(waterType).forEach { licence ->
                Text(licence)
            }
            if (waterType == WaterType.BOUNDARY) {
                if (boundaryNote.isNotBlank()) {
                    Text(boundaryNote, modifier = Modifier.padding(top = 8.dp))
                }
                Text(
                    "This spot is near the tidal boundary. Check the signs and official regulations.",
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }
}
