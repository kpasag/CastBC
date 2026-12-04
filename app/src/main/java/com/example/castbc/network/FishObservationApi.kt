package com.example.castbc.network

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.URLEncoder
import kotlin.math.asin
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.sin
import kotlin.math.sqrt

object FishObservationApi {
    private const val BASE_URL = "https://openmaps.gov.bc.ca/geo/pub/wfs"
    private const val LAYER = "pub:WHSE_FISH.FISS_FISH_OBSRVTN_PNT_SP"
    private const val MAX_RESULTS = 1000
    private const val NEARBY_RADIUS_KM = 5.0
    private const val EARTH_RADIUS_KM = 6371.0
    const val LATITUDE_KEY = "LATITUDE"
    const val LONGITUDE_KEY = "LONGITUDE"

    fun buildUrl(gazettedName: String): String {
        val filter = URLEncoder.encode("GAZETTED_NAME='$gazettedName'", "UTF-8")
        return "$BASE_URL?service=WFS&version=2.0.0&request=GetFeature" +
                "&typeName=$LAYER&outputFormat=json&srsName=EPSG:4326&count=$MAX_RESULTS&CQL_FILTER=$filter"
    }

    suspend fun fetchObservations(gazettedName: String): List<Map<String, Any?>> {
        val body = NetworkClient.getText(buildUrl(gazettedName))
        return parseObservations(body)
    }

    fun parseObservations(body: String): List<Map<String, Any?>> {
        val features = JSONObject(body).getJSONArray("features")
        val observations = mutableListOf<Map<String, Any?>>()
        for (i in 0 until features.length()) {
            val feature = features.getJSONObject(i)
            val properties = feature.getJSONObject("properties")
            val observation = mutableMapOf<String, Any?>()
            for (key in properties.keys()) {
                observation[key] = if (properties.isNull(key)) null else properties.get(key)
            }
            val coordinates = feature.optJSONObject("geometry")?.optJSONArray("coordinates")
            if (coordinates != null && coordinates.length() >= 2) {
                observation[LONGITUDE_KEY] = coordinates.getDouble(0)
                observation[LATITUDE_KEY] = coordinates.getDouble(1)
            }
            observations.add(observation)
        }
        return observations
    }

    fun nearby(
        observations: List<Map<String, Any?>>,
        latitude: Double,
        longitude: Double,
        radiusKm: Double = NEARBY_RADIUS_KM
    ): List<Map<String, Any?>> {
        return observations.filter { observation ->
            val lat = observation[LATITUDE_KEY] as? Double
            val lon = observation[LONGITUDE_KEY] as? Double
            lat != null && lon != null && distanceKm(latitude, longitude, lat, lon) <= radiusKm
        }
    }

    private fun distanceKm(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double {
        val dLat = Math.toRadians(lat2 - lat1)
        val dLon = Math.toRadians(lon2 - lon1)
        val a = sin(dLat / 2).pow(2) +
                cos(Math.toRadians(lat1)) * cos(Math.toRadians(lat2)) * sin(dLon / 2).pow(2)
        return 2 * EARTH_RADIUS_KM * asin(sqrt(a))
    }

    suspend fun distinctSpecies(observations: List<Map<String, Any?>>): List<String> =
        withContext(Dispatchers.Default) {
            observations
                .mapNotNull { it["SPECIES_NAME"] as? String }
                .distinct()
                .sorted()
        }
}
