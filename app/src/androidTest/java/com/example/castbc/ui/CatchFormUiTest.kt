package com.example.castbc.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextInput
import com.example.castbc.data.CatchLog
import com.example.castbc.data.Spot
import com.example.castbc.data.WaterBodyType
import com.example.castbc.data.WaterType
import com.example.castbc.logic.LengthUnits
import com.example.castbc.ui.screens.CatchFormScreen
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class CatchFormUiTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val riceLake = Spot(
        id = 1,
        name = "Rice Lake",
        waterBodyType = WaterBodyType.LAKE,
        waterType = WaterType.FRESH,
        commonSpecies = "Rainbow Trout",
        bestSeasons = "Spring",
        bestTimeOfDay = "Morning",
        isStocked = true,
        tips = ""
    )

    private val savedCatches = mutableListOf<CatchLog>()

    private fun showNewCatchForm(lengthUnit: String = LengthUnits.CM) {
        composeTestRule.setContent {
            CatchFormScreen(
                initialCatch = null,
                spots = listOf(riceLake),
                onSave = { savedCatches.add(it) },
                initialSpotId = riceLake.id,
                lengthUnit = lengthUnit
            )
        }
    }

    private fun tapSave() {
        composeTestRule.onNodeWithText("Save").performScrollTo().performClick()
    }

    @Test
    fun emptyForm_showsErrorAndDoesNotSave() {
        showNewCatchForm()
        tapSave()
        composeTestRule.onNodeWithText("Choose a species").performScrollTo().assertIsDisplayed()
        assertTrue(savedCatches.isEmpty())
    }

    @Test
    fun nonNumericLength_showsErrorAndDoesNotSave() {
        showNewCatchForm()
        composeTestRule.onNodeWithText("Rainbow Trout").performScrollTo().performClick()
        composeTestRule.onNodeWithText("Length (cm)").performScrollTo().performTextInput("abc")
        tapSave()
        composeTestRule.onNodeWithText("Enter the length as a number").performScrollTo().assertIsDisplayed()
        assertTrue(savedCatches.isEmpty())
    }

    @Test
    fun validCatch_savesOnceAndClearsTheForm() {
        showNewCatchForm()
        composeTestRule.onNodeWithText("Rainbow Trout").performScrollTo().performClick()
        composeTestRule.onNodeWithText("Length (cm)").performScrollTo().performTextInput("35.5")
        tapSave()

        assertEquals(1, savedCatches.size)
        val saved = savedCatches.first()
        assertEquals("Rainbow Trout", saved.species)
        assertEquals(35.5, saved.lengthCm, 0.0001)
        assertEquals(riceLake.id, saved.spotId)
        assertEquals(0, saved.id)
        composeTestRule.onNodeWithText("Catch saved. Log another or press back.").performScrollTo().assertIsDisplayed()
    }

    @Test
    fun lengthInInches_isSavedInCm() {
        showNewCatchForm(lengthUnit = LengthUnits.INCHES)
        composeTestRule.onNodeWithText("Rainbow Trout").performScrollTo().performClick()
        composeTestRule.onNodeWithText("Length (in)").performScrollTo().performTextInput("10")
        tapSave()

        assertEquals(1, savedCatches.size)
        assertEquals(25.4, savedCatches.first().lengthCm, 0.0001)
    }
}
