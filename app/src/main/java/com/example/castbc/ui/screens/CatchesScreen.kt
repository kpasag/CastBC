package com.example.castbc.ui.screens

import android.util.Log
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.castbc.data.CatchLog
import com.example.castbc.data.Spot
import com.example.castbc.ui.components.CatchCard
import com.example.castbc.ui.components.ConfirmDeleteDialog

@Composable
fun CatchesScreen(
    catches: List<CatchLog>,
    spots: List<Spot>,
    anglerName: String,
    lengthUnit: String,
    onCatchClick: (Int) -> Unit,
    onAddClick: () -> Unit,
    onDelete: (CatchLog) -> Unit
) {
    Log.d("*** CatchesScreen", "composed, ${catches.size} catches")
    var pendingDelete by remember { mutableStateOf<CatchLog?>(null) }

    Box(modifier = Modifier.fillMaxSize()) {
        Column {
            Text(
                if (anglerName.isBlank()) "Your catches" else "$anglerName's catches",
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(start = 16.dp, top = 16.dp, end = 16.dp)
            )
            Text(
                "${catches.size} logged",
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            if (catches.isEmpty()) {
                Text("No catches yet. Tap + to log one.", modifier = Modifier.padding(16.dp))
            }
            LazyColumn {
                items(catches, key = { it.id }) { catchLog ->
                    CatchCard(
                        catchLog = catchLog,
                        spotName = spots.find { it.id == catchLog.spotId }?.name ?: "Unknown spot",
                        lengthUnit = lengthUnit,
                        onClick = { onCatchClick(catchLog.id) },
                        onDeleteClick = { pendingDelete = catchLog }
                    )
                }
            }
        }
        FloatingActionButton(
            onClick = onAddClick,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        ) {
            Icon(Icons.Filled.Add, contentDescription = "Log a catch")
        }
    }

    pendingDelete?.let { catchLog ->
        ConfirmDeleteDialog(
            itemName = "this ${catchLog.species}",
            onConfirm = {
                onDelete(catchLog)
                pendingDelete = null
            },
            onDismiss = { pendingDelete = null }
        )
    }
}
