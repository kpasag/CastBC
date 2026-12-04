package com.example.castbc.ui.screens

import android.util.Log
import androidx.compose.foundation.layout.Box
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
    onCatchClick: (Int) -> Unit,
    onAddClick: () -> Unit,
    onDelete: (CatchLog) -> Unit
) {
    Log.d("*** CatchesScreen", "composed, ${catches.size} catches")
    var pendingDelete by remember { mutableStateOf<CatchLog?>(null) }

    Box(modifier = Modifier.fillMaxSize()) {
        if (catches.isEmpty()) {
            Text(
                "No catches yet. Tap + to log one.",
                modifier = Modifier.align(Alignment.Center)
            )
        } else {
            LazyColumn {
                items(catches, key = { it.id }) { catchLog ->
                    CatchCard(
                        catchLog = catchLog,
                        spotName = spots.find { it.id == catchLog.spotId }?.name ?: "Unknown spot",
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
