package com.example.castbc.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.example.castbc.logic.LengthUnits

private val lengthUnitOptions = listOf(
    LengthUnits.CM to "Centimetres (cm)",
    LengthUnits.INCHES to "Inches (in)"
)

@Composable
fun LengthUnitRadioList(selected: String, onSelected: (String) -> Unit) {
    Column(modifier = Modifier.selectableGroup()) {
        lengthUnitOptions.forEach { (unit, label) ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .selectable(selected = unit == selected, onClick = { onSelected(unit) }, role = Role.RadioButton)
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(selected = unit == selected, onClick = null)
                Text(label, modifier = Modifier.padding(start = 8.dp))
            }
        }
    }
}
