package com.example.castbc.data

import android.content.Context
import android.util.Log
import org.json.JSONArray

object SpotSeeder {
    private const val SPOTS_FILE = "spots.json"

    suspend fun seedIfEmpty(context: Context, spotDao: SpotDao) {
        if (spotDao.count() > 0) {
            return
        }
        val json = context.assets.open(SPOTS_FILE).bufferedReader().use { it.readText() }
        val spots = parseSpots(json)
        spotDao.insertAll(spots)
        Log.d("*** SpotSeeder", "seeded ${spots.size} spots")
    }

    fun parseSpots(json: String): List<Spot> {
        val array = JSONArray(json)
        val spots = mutableListOf<Spot>()
        for (i in 0 until array.length()) {
            val obj = array.getJSONObject(i)
            spots.add(
                Spot(
                    name = obj.getString("name"),
                    gazettedName = obj.optString("gazettedName"),
                    latitude = obj.getDouble("latitude"),
                    longitude = obj.getDouble("longitude"),
                    waterBodyType = WaterBodyType.valueOf(obj.getString("waterBodyType")),
                    waterType = WaterType.valueOf(obj.getString("waterType")),
                    boundaryNote = obj.optString("boundaryNote"),
                    commonSpecies = obj.getString("commonSpecies"),
                    bestSeasons = obj.getString("bestSeasons"),
                    bestTimeOfDay = obj.getString("bestTimeOfDay"),
                    isStocked = obj.getBoolean("isStocked"),
                    tideStationCode = obj.optString("tideStationCode"),
                    tips = obj.getString("tips"),
                    officialLink = obj.optString("officialLink")
                )
            )
        }
        return spots
    }
}
