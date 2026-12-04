package com.example.castbc.ui.routes

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import com.example.castbc.data.CatchDao
import com.example.castbc.data.CatchLog
import com.example.castbc.data.Spot
import com.example.castbc.ui.screens.CatchesScreen
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun CatchesRoute(
    catchDao: CatchDao,
    spots: List<Spot>,
    anglerName: String,
    lengthUnit: String,
    onCatchClick: (Int) -> Unit,
    onAddClick: () -> Unit
) {
    var catches by remember { mutableStateOf<List<CatchLog>>(emptyList()) }
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        catches = withContext(Dispatchers.IO) { catchDao.getAll() }
    }

    CatchesScreen(
        catches = catches,
        spots = spots,
        anglerName = anglerName,
        lengthUnit = lengthUnit,
        onCatchClick = onCatchClick,
        onAddClick = onAddClick,
        onDelete = { catchLog ->
            scope.launch {
                withContext(Dispatchers.IO) {
                    catchDao.delete(catchLog)
                }
                catches = catches - catchLog
                Log.d("*** CatchesRoute", "deleted catch ${catchLog.id}")
            }
        }
    )
}
