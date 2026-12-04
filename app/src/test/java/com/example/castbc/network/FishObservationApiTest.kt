package com.example.castbc.network

import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class FishObservationApiTest {
    private val body = """
        {"type":"FeatureCollection","features":[
          {"geometry":{"type":"Point","coordinates":[-123.013,49.359]},
           "properties":{"SPECIES_NAME":"Rainbow Trout","LIFE_STAGE":"Adult","ACTIVITY":null}},
          {"geometry":{"type":"Point","coordinates":[-123.012,49.358]},
           "properties":{"SPECIES_NAME":"Cutthroat Trout","LIFE_STAGE":null,"ACTIVITY":null}},
          {"geometry":{"type":"Point","coordinates":[-123.013,49.359]},
           "properties":{"SPECIES_NAME":"Rainbow Trout","LIFE_STAGE":"Fry","ACTIVITY":null}},
          {"geometry":{"type":"Point","coordinates":[-127.432,50.521]},
           "properties":{"SPECIES_NAME":"Chinook Salmon","LIFE_STAGE":null,"ACTIVITY":null}}
        ]}
    """.trimIndent()

    @Test
    fun parse_turnsEachFeatureIntoAMap() {
        val observations = FishObservationApi.parseObservations(body)
        assertEquals(4, observations.size)
        assertEquals("Rainbow Trout", observations[0]["SPECIES_NAME"])
        assertEquals(49.359, observations[0][FishObservationApi.LATITUDE_KEY] as Double, 0.0001)
    }

    @Test
    fun parse_turnsJsonNullIntoKotlinNull() {
        assertNull(FishObservationApi.parseObservations(body)[0]["ACTIVITY"])
    }

    @Test
    fun nearby_dropsObservationsFromOtherLakesWithTheSameName() {
        val observations = FishObservationApi.parseObservations(body)
        assertEquals(3, FishObservationApi.nearby(observations, 49.357, -123.013).size)
    }

    @Test
    fun distinctSpecies_removesDuplicatesAndSorts() = runBlocking {
        val observations = FishObservationApi.parseObservations(body)
        assertEquals(
            listOf("Chinook Salmon", "Cutthroat Trout", "Rainbow Trout"),
            FishObservationApi.distinctSpecies(observations)
        )
    }
}
