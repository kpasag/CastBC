package com.example.castbc.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Star
import androidx.compose.ui.graphics.vector.ImageVector

data class BottomTab(val route: String, val label: String, val icon: ImageVector)

val bottomTabs = listOf(
    BottomTab(Routes.MAP, "Map", Icons.Filled.Place),
    BottomTab(Routes.SPOTS, "Spots", Icons.AutoMirrored.Filled.List),
    BottomTab(Routes.CATCHES, "Catches", Icons.Filled.Star),
    BottomTab(Routes.LEARN, "Learn", Icons.Filled.Info)
)
