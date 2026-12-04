package com.example.castbc.ui.screens

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.castbc.data.LearnTopic
import com.example.castbc.data.licenceTopics
import com.example.castbc.data.speciesTopics
import com.example.castbc.data.techniqueTopics

private val learnTabs = listOf("Species", "Techniques", "Licences")

@Suppress("DEPRECATION")
@Composable
fun LearnScreen() {
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }
    Log.d("*** LearnScreen", "composed, tab = $selectedTab")

    Column {
        TabRow(selectedTabIndex = selectedTab) {
            learnTabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(title) }
                )
            }
        }
        val topics = when (selectedTab) {
            0 -> speciesTopics
            1 -> techniqueTopics
            else -> licenceTopics
        }
        LazyColumn {
            items(topics, key = { it.title }) { topic ->
                LearnTopicCard(topic)
            }
        }
    }
}

@Composable
private fun LearnTopicCard(topic: LearnTopic) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(topic.title, style = MaterialTheme.typography.titleMedium)
            Text(topic.body, style = MaterialTheme.typography.bodyMedium)
        }
    }
}
