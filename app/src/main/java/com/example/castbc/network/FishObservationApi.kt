package com.example.castbc.network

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
        // ===== TODO (you) 9: get the text with NetworkClient.getText(buildUrl(gazettedName)),
        // then turn each feature's "properties" object into a Map<String, Any?> =====
        return emptyList()
    }

    suspend fun distinctSpecies(observations: List<Map<String, Any?>>): List<String> {
        // ===== TODO (you) 10: on Dispatchers.Default, read "SPECIES_NAME" from each map,
        // drop nulls, remove duplicates and sort =====
        return emptyList()
    }
}
