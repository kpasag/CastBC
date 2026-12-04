package com.example.castbc.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.isSelectable
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import com.example.castbc.data.Spot
import com.example.castbc.data.WaterBodyType
import com.example.castbc.data.WaterType
import com.example.castbc.ui.screens.SpotsScreen
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class SpotsSearchUiTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private fun spot(id: Int, name: String, waterType: WaterType) = Spot(
        id = id,
        name = name,
        waterBodyType = WaterBodyType.LAKE,
        waterType = waterType,
        commonSpecies = "Rainbow Trout",
        bestSeasons = "",
        bestTimeOfDay = "",
        isStocked = false,
        tips = ""
    )

    private val spots = listOf(
        spot(1, "Rice Lake", WaterType.FRESH),
        spot(2, "Lafarge Lake", WaterType.FRESH),
        spot(3, "Ambleside Beach", WaterType.TIDAL)
    )

    @Test
    fun typingRice_leavesOnlyRiceLake() {
        composeTestRule.setContent { SpotsScreen(spots = spots, onSpotClick = {}) }
        composeTestRule.onNodeWithText("Search spots").performTextInput("Rice")
        composeTestRule.onNodeWithText("Rice Lake").assertIsDisplayed()
        composeTestRule.onNodeWithText("Lafarge Lake").assertDoesNotExist()
        composeTestRule.onNodeWithText("Ambleside Beach").assertDoesNotExist()
    }

    @Test
    fun tidalChip_showsOnlyTidalSpots() {
        composeTestRule.setContent { SpotsScreen(spots = spots, onSpotClick = {}) }
        composeTestRule.onNode(hasText("Tidal") and isSelectable()).performClick()
        composeTestRule.onNodeWithText("Ambleside Beach").assertIsDisplayed()
        composeTestRule.onNodeWithText("Rice Lake").assertDoesNotExist()
    }

    @Test
    fun tappingACard_reportsItsId() {
        var clickedId = 0
        composeTestRule.setContent { SpotsScreen(spots = spots, onSpotClick = { clickedId = it }) }
        composeTestRule.onNodeWithText("Lafarge Lake").performClick()
        assertEquals(2, clickedId)
    }
}
