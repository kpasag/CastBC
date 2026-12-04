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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.navArgument
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.castbc.data.CatchLog
import com.example.castbc.data.DatabaseProvider
import com.example.castbc.data.Spot
import com.example.castbc.data.SpotSeeder
import com.example.castbc.network.FishObservationApi
import com.example.castbc.network.WeatherApi
import com.example.castbc.network.WeatherInfo
import com.example.castbc.ui.screens.CatchFormScreen
import com.example.castbc.ui.screens.CatchesScreen
import com.example.castbc.ui.screens.LearnScreen
import com.example.castbc.ui.screens.MapScreen
import com.example.castbc.ui.screens.SettingsScreen
import com.example.castbc.ui.screens.SpotDetailScreen
import com.example.castbc.ui.screens.SpotsScreen
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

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
    val context = LocalContext.current
    val db = remember { DatabaseProvider.getDatabase(context) }
    var spots by remember { mutableStateOf<List<Spot>>(emptyList()) }

    LaunchedEffect(Unit) {
        spots = withContext(Dispatchers.IO) {
            SpotSeeder.seedIfEmpty(context, db.spotDao())
            db.spotDao().getAll()
        }
    }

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
                    spots = spots,
                    onSpotClick = { id -> navController.navigate("spot/$id") }
                ) }
            composable(
                route = "spot/{spotId}",
                arguments = listOf(navArgument("spotId") { type = NavType.IntType })
            ) { entry ->
                val spotId = entry.arguments?.getInt("spotId") ?: 0
                val spot = spots.find { it.id == spotId }
                var weather by remember { mutableStateOf<WeatherInfo?>(null) }
                var isWeatherLoading by remember { mutableStateOf(false) }
                var weatherError by remember { mutableStateOf<String?>(null) }

                LaunchedEffect(spot) {
                    if (spot == null) {
                        return@LaunchedEffect
                    }
                    Log.d("*** CastBcApp", "loading weather for ${spot.name}")
                    isWeatherLoading = true
                    weatherError = null
                    try {
                        weather = WeatherApi.fetchWeather(spot.latitude, spot.longitude)
                        Log.d("*** CastBcApp", "weather loaded: $weather")
                    } catch (e: Exception) {
                        weatherError = "Could not load the weather. Check your connection."
                        Log.e("*** CastBcApp", "weather failed", e)
                    } finally {
                        isWeatherLoading = false
                    }
                }

                var recordedSpecies by remember { mutableStateOf<List<String>>(emptyList()) }
                var isSpeciesLoading by remember { mutableStateOf(false) }
                var speciesError by remember { mutableStateOf<String?>(null) }

                LaunchedEffect(spot) {
                    if (spot == null || spot.gazettedName.isBlank()) {
                        return@LaunchedEffect
                    }
                    isSpeciesLoading = true
                    speciesError = null
                    try {
                        val observations = FishObservationApi.fetchObservations(spot.gazettedName)
                        Log.d("*** CastBcApp", "${observations.size} fish observations for ${spot.gazettedName}")
                        recordedSpecies = FishObservationApi.distinctSpecies(observations)
                    } catch (e: Exception) {
                        speciesError = "Could not load fish records. Check your connection."
                        Log.e("*** CastBcApp", "fish observations failed", e)
                    } finally {
                        isSpeciesLoading = false
                    }
                }

                SpotDetailScreen(
                    spot = spot,
                    weather = weather,
                    isWeatherLoading = isWeatherLoading,
                    weatherError = weatherError,
                    recordedSpecies = recordedSpecies,
                    isSpeciesLoading = isSpeciesLoading,
                    speciesError = speciesError
                )
            }
            composable("catches") {
                var catches by remember { mutableStateOf<List<CatchLog>>(emptyList()) }
                val scope = rememberCoroutineScope()

                LaunchedEffect(Unit) {
                    catches = withContext(Dispatchers.IO) { db.catchDao().getAll() }
                }

                CatchesScreen(
                    catches = catches,
                    spots = spots,
                    onCatchClick = { id -> navController.navigate("catch/edit/$id") },
                    onAddClick = { navController.navigate("catch/edit/0") },
                    onDelete = { catchLog ->
                        scope.launch {
                            withContext(Dispatchers.IO) {
                                db.catchDao().delete(catchLog)
                            }
                            catches = catches - catchLog
                        }
                        Log.d("*** CastBcApp", "delete requested for catch ${catchLog.id}")
                    }
                )
            }
            composable(
                route = "catch/edit/{catchId}",
                arguments = listOf(navArgument("catchId") { type = NavType.IntType })
            ) { entry ->
                val catchId = entry.arguments?.getInt("catchId") ?: 0
                var existingCatch by remember { mutableStateOf<CatchLog?>(null) }
                val scope = rememberCoroutineScope()

                LaunchedEffect(catchId) {
                    if (catchId != 0) {
                        existingCatch = withContext(Dispatchers.IO) { db.catchDao().getById(catchId) }
                    }
                }

                CatchFormScreen(
                    initialCatch = existingCatch,
                    spots = spots,
                    onSave = { catchLog ->
                        scope.launch {
                            withContext(Dispatchers.IO) {
                                if (catchLog.id == 0 ) {
                                    db.catchDao().insert(catchLog)
                                } else {
                                    db.catchDao().update(catchLog)
                                }
                            }
                            if (catchLog.id != 0) {
                                navController.popBackStack()
                            }
                        }
                        Log.d("*** CastBcApp", "save requested for $catchLog")
                    }
                )
            }
            composable("learn") { LearnScreen() }
            composable("settings") { SettingsScreen() }
        }

    }
}