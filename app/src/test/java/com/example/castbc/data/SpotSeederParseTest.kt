package com.example.castbc.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test

class SpotSeederParseTest {
    private val json = """
        [
          {
            "name": "Rice Lake", "gazettedName": "RICE LAKE", "latitude": 49.357, "longitude": -123.013,
            "waterBodyType": "LAKE", "waterType": "FRESH", "boundaryNote": "",
            "commonSpecies": "Rainbow Trout", "bestSeasons": "Spring, Fall", "bestTimeOfDay": "Early morning",
            "isStocked": true, "tideStationCode": "", "tips": "Docks", "officialLink": "https://www.gofishbc.com"
          },
          {
            "name": "Fraser River (Mission)", "gazettedName": "FRASER RIVER", "latitude": 49.129, "longitude": -122.301,
            "waterBodyType": "RIVER", "waterType": "BOUNDARY", "boundaryNote": "Tidal below the bridge",
            "commonSpecies": "White Sturgeon", "bestSeasons": "Fall", "bestTimeOfDay": "Evening",
            "isStocked": false, "tideStationCode": "", "tips": "Catch and release", "officialLink": ""
          }
        ]
    """.trimIndent()

    @Test
    fun parse_readsEverySpot() {
        assertEquals(2, SpotSeeder.parseSpots(json).size)
    }

    @Test
    fun parse_readsFieldsAndEnums() {
        val fraser = SpotSeeder.parseSpots(json)[1]
        assertEquals("Fraser River (Mission)", fraser.name)
        assertEquals(WaterType.BOUNDARY, fraser.waterType)
        assertEquals(WaterBodyType.RIVER, fraser.waterBodyType)
        assertEquals("Tidal below the bridge", fraser.boundaryNote)
        assertEquals(-122.301, fraser.longitude, 0.0001)
        assertFalse(fraser.isStocked)
        assertFalse(fraser.isFavourite)
    }

    @Test
    fun parse_leavesIdForRoomToGenerate() {
        SpotSeeder.parseSpots(json).forEach { assertEquals(0, it.id) }
    }
}
