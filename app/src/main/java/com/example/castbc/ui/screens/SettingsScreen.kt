package com.example.castbc.ui.screens

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.castbc.ui.components.LengthUnitRadioList

@Composable
fun SettingsScreen(
    anglerName: String,
    lengthUnit: String,
    onSaveName: (String) -> Unit,
    onUnitSelected: (String) -> Unit
) {
    Log.d("*** SettingsScreen", "composed, name = $anglerName, unit = $lengthUnit")
    var nameText by remember(anglerName) { mutableStateOf(anglerName) }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Angler name", style = MaterialTheme.typography.titleMedium)
        OutlinedTextField(
            value = nameText,
            onValueChange = { nameText = it },
            label = { Text("Your name") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                onClick = { onSaveName(nameText.trim()) },
                enabled = nameText.trim() != anglerName
            ) {
                Text("Save")
            }
            OutlinedButton(
                onClick = {
                    nameText = ""
                    onSaveName("")
                },
                enabled = anglerName.isNotEmpty() || nameText.isNotEmpty()
            ) {
                Text("Clear")
            }
        }

        Text("Length unit", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(top = 16.dp))
        LengthUnitRadioList(selected = lengthUnit, onSelected = onUnitSelected)
    }
}
