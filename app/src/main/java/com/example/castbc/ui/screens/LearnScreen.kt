package com.example.castbc.ui.screens

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

private val learnTabs = listOf("Species", "Techniques", "Licences");

@Composable
fun LearnScreen() {
    var selectedTab by remember { mutableIntStateOf(0) }
    Log.d("*** Learn", "composed");
    Text("Learn");

    Column {
        TabRow(selectedTabIndex = selectedTab) {
            learnTabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index},
                    text = { Text(title)}
                )
            }
        }
        when (selectedTab) {
            0 -> Text("Species")
            1 -> Text("Techniques")
            2 -> Text("Licences")
        }
    }
}