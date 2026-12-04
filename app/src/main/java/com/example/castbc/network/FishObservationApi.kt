package com.example.castbc.network

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.URLEncoder

object FishObservationApi {
    private const val BASE_URL = "https://openmaps.gov.bc.ca/geo/pub/wfs"
    private const val LAYER = "pub:WHSE_FISH.FISS_FISH_OBSRVTN_PNT_SP"
    private const val MAX_RESULTS = 1000

    fun buildUrl(gazettedName: String): String {
        val filter = URLEncoder.encode("GAZETTED_NAME='$gazettedName'", "UTF-8")
        return "$BASE_URL?service=WFS&version=2.0.0&request=GetFeature" +
                "&typeName=$LAYER&outputFormat=json&count=$MAX_RESULTS&CQL_FILTER=$filter"
    }

    suspend fun fetchObservations(gazettedName: String): List<Map<String, Any?>> {
        val body = NetworkClient.getText(buildUrl(gazettedName))
        return parseObservations(body)
    }

    fun parseObservations(body: String): List<Map<String, Any?>> {
        val features = JSONObject(body).getJSONArray("features")
        val observations = mutableListOf<Map<String, Any?>>()
        for (i in 0 until features.length()) {
            val properties = features.getJSONObject(i).getJSONObject("properties")
            val observation = mutableMapOf<String, Any?>()
            for (key in properties.keys()) {
                observation[key] = if (properties.isNull(key)) null else properties.get(key)
            }
            observations.add(observation)
        }
        return observations
    }

    suspend fun distinctSpecies(observations: List<Map<String, Any?>>): List<String> =
        withContext(Dispatchers.Default) {
            observations
                .mapNotNull { it["SPECIES_NAME"] as? String }
                .distinct()
                .sorted()
        }
}
