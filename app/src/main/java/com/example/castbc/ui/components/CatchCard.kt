package com.example.castbc.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.castbc.data.CatchLog
import com.example.castbc.logic.LengthUnits
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun CatchCard(
    catchLog: CatchLog,
    spotName: String,
    lengthUnit: String,
    onClick: () -> Unit,
    onDeleteClick: () -> Unit
) {
    val date = SimpleDateFormat("MMM d, yyyy", Locale.getDefault()).format(Date(catchLog.caughtAtMillis))
    val released = if (catchLog.wasReleased) "Released" else "Kept"
    val weight = if (catchLog.weightKg > 0.0) ", ${catchLog.weightKg} kg" else ""

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(catchLog.species, style = MaterialTheme.typography.titleMedium)
                Text("$spotName, $date", style = MaterialTheme.typography.bodySmall)
                Text(
                    "${LengthUnits.format(catchLog.lengthCm, lengthUnit)}$weight, $released",
                    style = MaterialTheme.typography.bodySmall
                )
            }
            IconButton(onClick = onDeleteClick) {
                Icon(Icons.Filled.Delete, contentDescription = "Delete catch")
            }
        }
    }
}
