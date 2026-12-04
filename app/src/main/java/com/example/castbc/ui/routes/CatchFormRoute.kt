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
import com.example.castbc.ui.navigation.Routes
import com.example.castbc.ui.screens.CatchFormScreen
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun CatchFormRoute(
    catchDao: CatchDao,
    catchId: Int,
    initialSpotId: Int,
    spots: List<Spot>,
    lengthUnit: String,
    onEditSaved: () -> Unit
) {
    var existingCatch by remember { mutableStateOf<CatchLog?>(null) }
    val scope = rememberCoroutineScope()

    LaunchedEffect(catchId) {
        if (catchId != Routes.NEW_CATCH_ID) {
            existingCatch = withContext(Dispatchers.IO) { catchDao.getById(catchId) }
        }
    }

    CatchFormScreen(
        initialCatch = existingCatch,
        spots = spots,
        initialSpotId = initialSpotId,
        lengthUnit = lengthUnit,
        onSave = { catchLog ->
            scope.launch {
                val isNew = catchLog.id == Routes.NEW_CATCH_ID
                withContext(Dispatchers.IO) {
                    if (isNew) {
                        catchDao.insert(catchLog)
                    } else {
                        catchDao.update(catchLog)
                    }
                }
                Log.d("*** CatchFormRoute", if (isNew) "inserted $catchLog" else "updated $catchLog")
                if (!isNew) {
                    onEditSaved()
                }
            }
        }
    )
}
