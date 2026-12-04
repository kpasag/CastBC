package com.example.castbc.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.castbc.logic.LengthUnits
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class SettingsRepository(private val context: Context) {

    companion object {
        private val ANGLER_NAME_KEY = stringPreferencesKey("angler_name")
        private val LENGTH_UNIT_KEY = stringPreferencesKey("length_unit")
    }

    val anglerNameFlow: Flow<String> = context.dataStore.data.map { preferences ->
        preferences[ANGLER_NAME_KEY] ?: ""
    }

    val lengthUnitFlow: Flow<String> = context.dataStore.data.map { preferences ->
        preferences[LENGTH_UNIT_KEY] ?: LengthUnits.CM
    }

    suspend fun saveAnglerName(name: String) {
        context.dataStore.edit { preferences ->
            preferences[ANGLER_NAME_KEY] = name
        }
    }

    suspend fun saveLengthUnit(unit: String) {
        context.dataStore.edit { preferences ->
            preferences[LENGTH_UNIT_KEY] = unit
        }
    }
}
