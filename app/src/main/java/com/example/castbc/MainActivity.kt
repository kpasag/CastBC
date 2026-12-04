package com.example.castbc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.example.castbc.data.SettingsRepository
import com.example.castbc.ui.theme.CastBCTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        val settings = SettingsRepository(this)
        setContent {
            CastBCTheme {
                CastBcApp(settings = settings)
            }
        }
    }
}
