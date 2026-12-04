package com.example.castbc.ui.navigation

object Routes {
    const val MAP = "map"
    const val SPOTS = "spots"
    const val CATCHES = "catches"
    const val LEARN = "learn"
    const val SETTINGS = "settings"

    const val SPOT_ID_ARG = "spotId"
    const val CATCH_ID_ARG = "catchId"
    const val NEW_CATCH_ID = 0
    const val NO_SPOT_ID = 0

    const val SPOT_DETAIL = "spot/{$SPOT_ID_ARG}"
    const val CATCH_FORM = "catch/edit/{$CATCH_ID_ARG}?$SPOT_ID_ARG={$SPOT_ID_ARG}"

    fun spotDetail(spotId: Int): String = "spot/$spotId"

    fun catchForm(catchId: Int, spotId: Int = NO_SPOT_ID): String = "catch/edit/$catchId?$SPOT_ID_ARG=$spotId"

    fun titleFor(route: String?): String = when (route) {
        SPOT_DETAIL -> "Spot details"
        CATCH_FORM -> "Log a catch"
        SETTINGS -> "Settings"
        else -> "CastBC"
    }
}
