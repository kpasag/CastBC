package com.example.castbc.ui.screens

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.castbc.data.CatchLog
import com.example.castbc.data.Spot
import com.example.castbc.ui.components.SpotPicker

@Composable
fun CatchFormScreen(
    initialCatch: CatchLog?,
    spots: List<Spot>,
    onSave: (CatchLog) -> Unit
) {
    Log.d("*** CatchFormScreen", "composed, editing = ${initialCatch?.id}")

    var spotId by remember { mutableIntStateOf(0) }
    var species by remember { mutableStateOf("") }
    var lengthText by remember { mutableStateOf("") }
    var weightText by remember { mutableStateOf("") }
    var method by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }
    var wasReleased by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    // ===== TODO (you) 1: LaunchedEffect(initialCatch) that fills the fields when editing =====

    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        SpotPicker(spots = spots, selectedSpotId = spotId, onSpotSelected = { spotId = it })

        // ===== TODO (you) 2: SpeciesRadioList(selected = species, onSelected = { species = it }) =====

        // ===== TODO (you) 3: OutlinedTextFields for length (cm), weight (kg), method, notes =====

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = wasReleased, onCheckedChange = { wasReleased = it })
            Text("Released")
        }

        errorMessage?.let { message ->
            Text(message, color = MaterialTheme.colorScheme.error)
        }

        // ===== TODO (you) 4: Save Button: validate with CatchValidator, call onSave, clear if new =====
    }
}
