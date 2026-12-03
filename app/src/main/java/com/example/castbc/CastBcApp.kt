package com.example.castbc

import android.util.Log
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.navArgument
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.castbc.data.sampleSpots
import com.example.castbc.ui.screens.CatchesScreen
import com.example.castbc.ui.screens.LearnScreen
import com.example.castbc.ui.screens.MapScreen
import com.example.castbc.ui.screens.SettingsScreen
import com.example.castbc.ui.screens.SpotDetailScreen
import com.example.castbc.ui.screens.SpotsScreen

data class BottomTab(val route: String, val label: String, val icon: ImageVector);

private val bottomTabs = listOf(
    BottomTab("map", "Map", Icons.Filled.Place),
    BottomTab("spots", "Spots", Icons.AutoMirrored.Filled.List),
    BottomTab("catches", "Catches", Icons.Filled.Star),
    BottomTab("learn", "Learn", Icons.Filled.Info)
);

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CastBcApp() {
    val navController = rememberNavController();
    val backStackEntry by navController.currentBackStackEntryAsState();
    val currentRoute = backStackEntry?.destination?.route;
    val isTabRoute = bottomTabs.any { it.route == currentRoute }

    Scaffold(
        topBar = { TopAppBar(
            title = { Text("CastBC") },
            navigationIcon = {
                if (!isTabRoute) {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            },
            actions = {
                if (isTabRoute) {
                    IconButton(onClick = { navController.navigate("settings")}) {
                        Icon(Icons.Filled.Settings, contentDescription = "Settings")
                    }
                }
            }
        ) },
        bottomBar = {
            NavigationBar {
                bottomTabs.forEach { tab ->
                    NavigationBarItem(
                        selected = currentRoute == tab.route,
                        onClick = {
                            navController.navigate(tab.route) {
                                popUpTo(navController.graph.startDestinationId)
                                launchSingleTop = true
                            }
                        },
                        icon = { Icon(tab.icon, contentDescription = tab.label) },
                        label = {Text(tab.label)}
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "map",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("map") { MapScreen()}
            composable("spots") {
                SpotsScreen(
                    spots = sampleSpots,
                    onSpotClick = { id -> navController.navigate("spot/$id") }
                ) }
            composable(
                route = "spot/{spotId}",
                arguments = listOf(navArgument("spotId") { type = NavType.IntType })
            ) { entry ->
                val spotId = entry.arguments?.getInt("spotId") ?: 0
                Log.d("*** CastBcApp", "opening spot $spotId")
                SpotDetailScreen(spot = sampleSpots.find { it.id == spotId })
            }
            composable("catches") { CatchesScreen() }
            composable("learn") { LearnScreen() }
            composable("settings") { SettingsScreen() }
        }

    }
}