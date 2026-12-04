package com.example.castbc

import android.util.Log
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.castbc.data.DatabaseProvider
import com.example.castbc.data.SettingsRepository
import com.example.castbc.data.Spot
import com.example.castbc.data.SpotSeeder
import com.example.castbc.logic.LengthUnits
import com.example.castbc.ui.navigation.CastBcBottomBar
import com.example.castbc.ui.navigation.CastBcTopBar
import com.example.castbc.ui.navigation.Routes
import com.example.castbc.ui.navigation.bottomTabs
import com.example.castbc.ui.routes.CatchFormRoute
import com.example.castbc.ui.routes.CatchesRoute
import com.example.castbc.ui.routes.SpotDetailRoute
import com.example.castbc.ui.screens.LearnScreen
import com.example.castbc.ui.screens.MapScreen
import com.example.castbc.ui.screens.SettingsScreen
import com.example.castbc.ui.screens.SpotsScreen
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun CastBcApp(settings: SettingsRepository) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val isTabRoute = bottomTabs.any { it.route == currentRoute }
    val context = LocalContext.current
    val db = remember { DatabaseProvider.getDatabase(context) }
    val scope = rememberCoroutineScope()

    val anglerName by settings.anglerNameFlow.collectAsState(initial = "")
    val lengthUnit by settings.lengthUnitFlow.collectAsState(initial = LengthUnits.CM)
    var spots by remember { mutableStateOf<List<Spot>>(emptyList()) }

    LaunchedEffect(Unit) {
        spots = withContext(Dispatchers.IO) {
            SpotSeeder.seedIfEmpty(context, db.spotDao())
            db.spotDao().getAll()
        }
    }

    val toggleFavourite: (Spot) -> Unit = { spot ->
        scope.launch {
            val updated = spot.copy(isFavourite = !spot.isFavourite)
            withContext(Dispatchers.IO) { db.spotDao().update(updated) }
            spots = spots.map { if (it.id == updated.id) updated else it }
            Log.d("*** CastBcApp", "${updated.name} favourite = ${updated.isFavourite}")
        }
    }

    Scaffold(
        topBar = {
            CastBcTopBar(
                currentRoute = currentRoute,
                isTabRoute = isTabRoute,
                onBack = { navController.popBackStack() },
                onSettings = { navController.navigate(Routes.SETTINGS) }
            )
        },
        bottomBar = {
            CastBcBottomBar(
                currentRoute = currentRoute,
                onTabSelected = { route ->
                    navController.navigate(route) {
                        popUpTo(navController.graph.startDestinationId)
                        launchSingleTop = true
                    }
                }
            )
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Routes.MAP,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Routes.MAP) {
                MapScreen(spots = spots, onSpotClick = { id -> navController.navigate(Routes.spotDetail(id)) })
            }
            composable(Routes.SPOTS) {
                SpotsScreen(
                    spots = spots,
                    onSpotClick = { id -> navController.navigate(Routes.spotDetail(id)) },
                    onSpotLongClick = toggleFavourite
                )
            }
            composable(
                route = Routes.SPOT_DETAIL,
                arguments = listOf(navArgument(Routes.SPOT_ID_ARG) { type = NavType.IntType })
            ) { entry ->
                val spotId = entry.arguments?.getInt(Routes.SPOT_ID_ARG) ?: Routes.NO_SPOT_ID
                SpotDetailRoute(
                    spot = spots.find { it.id == spotId },
                    onToggleFavourite = toggleFavourite,
                    onLogCatch = { id -> navController.navigate(Routes.catchForm(Routes.NEW_CATCH_ID, id)) }
                )
            }
            composable(Routes.CATCHES) {
                CatchesRoute(
                    catchDao = db.catchDao(),
                    spots = spots,
                    anglerName = anglerName,
                    lengthUnit = lengthUnit,
                    onCatchClick = { id -> navController.navigate(Routes.catchForm(id)) },
                    onAddClick = { navController.navigate(Routes.catchForm(Routes.NEW_CATCH_ID)) }
                )
            }
            composable(
                route = Routes.CATCH_FORM,
                arguments = listOf(
                    navArgument(Routes.CATCH_ID_ARG) { type = NavType.IntType },
                    navArgument(Routes.SPOT_ID_ARG) {
                        type = NavType.IntType
                        defaultValue = Routes.NO_SPOT_ID
                    }
                )
            ) { entry ->
                CatchFormRoute(
                    catchDao = db.catchDao(),
                    catchId = entry.arguments?.getInt(Routes.CATCH_ID_ARG) ?: Routes.NEW_CATCH_ID,
                    initialSpotId = entry.arguments?.getInt(Routes.SPOT_ID_ARG) ?: Routes.NO_SPOT_ID,
                    spots = spots,
                    lengthUnit = lengthUnit,
                    onEditSaved = { navController.popBackStack() }
                )
            }
            composable(Routes.LEARN) { LearnScreen() }
            composable(Routes.SETTINGS) {
                SettingsScreen(
                    anglerName = anglerName,
                    lengthUnit = lengthUnit,
                    onSaveName = { name -> scope.launch { settings.saveAnglerName(name) } },
                    onUnitSelected = { unit -> scope.launch { settings.saveLengthUnit(unit) } }
                )
            }
        }
    }
}
