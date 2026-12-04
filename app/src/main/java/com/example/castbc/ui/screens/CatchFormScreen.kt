package com.example.castbc.ui.screens

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.castbc.data.CatchLog
import com.example.castbc.data.Spot
import com.example.castbc.logic.CatchValidator
import com.example.castbc.logic.LengthUnits
import com.example.castbc.ui.components.SpeciesRadioList
import com.example.castbc.ui.components.SpotPicker

@Composable
fun CatchFormScreen(
    initialCatch: CatchLog?,
    spots: List<Spot>,
    onSave: (CatchLog) -> Unit,
    initialSpotId: Int = 0,
    lengthUnit: String = LengthUnits.CM
) {
    Log.d("*** CatchFormScreen", "composed, editing = ${initialCatch?.id}")

    var spotId by remember { mutableIntStateOf(initialSpotId) }
    var species by remember { mutableStateOf("") }
    var lengthText by remember { mutableStateOf("") }
    var weightText by remember { mutableStateOf("") }
    var method by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }
    var wasReleased by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var isSaved by remember { mutableStateOf(false) }

    LaunchedEffect(initialCatch) {
        if (initialCatch != null) {
            species = initialCatch.species
            spotId = initialCatch.spotId
            method = initialCatch.method
            wasReleased = initialCatch.wasReleased
            notes = initialCatch.notes
            lengthText = LengthUnits.formatNumber(initialCatch.lengthCm, lengthUnit)
            weightText = if (initialCatch.weightKg == 0.0) "" else initialCatch.weightKg.toString()
        }
    }

    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        SpotPicker(spots = spots, selectedSpotId = spotId, onSpotSelected = { spotId = it })

        SpeciesRadioList(selected = species, onSelected = {species = it})

        OutlinedTextField(
            value = lengthText,
            onValueChange = {lengthText = it},
            label = { Text("Length ($lengthUnit)")},
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = weightText,
            onValueChange = { weightText = it },
            label = { Text("Weight (kg)")},
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = method,
            onValueChange = { method = it},
            label = { Text("Method")},
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = notes,
            onValueChange = { notes = it },
            label = { Text("Notes")},
            minLines = 3,
            modifier = Modifier.fillMaxWidth()
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = wasReleased, onCheckedChange = { wasReleased = it })
            Text("Released")
        }

        errorMessage?.let { message ->
            Text(message, color = MaterialTheme.colorScheme.error)
        }

        if (isSaved) {
            Text("Catch saved. Log another or press back.", color = MaterialTheme.colorScheme.primary)
        }

        Button(
            onClick = {
                val enteredLength = lengthText.toDoubleOrNull()
                val lengthCmText = enteredLength?.let { LengthUnits.toCm(it, lengthUnit).toString() } ?: lengthText
                val error = CatchValidator.validate(species, spotId, lengthCmText, weightText)
                isSaved = false
                if ( error == null) {
                    errorMessage = null
                    onSave(
                        CatchLog(
                            id = initialCatch?.id ?: 0,
                            lengthCm = lengthCmText.toDouble(),
                            weightKg = weightText.toDoubleOrNull() ?: 0.0,
                            caughtAtMillis = initialCatch?.caughtAtMillis ?: System.currentTimeMillis(),
                            method = method,
                            species = species,
                            wasReleased = wasReleased,
                            notes = notes,
                            spotId = spotId

                        )
                    )
                    if (initialCatch == null) {
                        species = ""
                        lengthText = ""
                        weightText = ""
                        method = ""
                        notes = ""
                        wasReleased = false
                        isSaved = true
                    }
                } else {
                    errorMessage = error
                }
            },
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp)

        ) {
            Text("Save")
        }
    }
}
