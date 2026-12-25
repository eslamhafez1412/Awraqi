package com.eslam.awraqi

import com.eslam.awraqi.alerts.*
import com.eslam.awraqi.data.*
import com.eslam.awraqi.storage.*
import com.eslam.awraqi.theme.*
import com.eslam.awraqi.ui.*

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import android.view.View
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.activity.compose.setContent
import androidx.activity.ComponentActivity
import kotlinx.coroutines.delay
import androidx.work.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: android.os.Bundle?) {
        var keepSplash = true
        runCatching {
            val splash = installSplashScreen()
            splash.setKeepOnScreenCondition { keepSplash }
        }
        super.onCreate(savedInstanceState)
        runCatching { Repo.load(this) }
        runCatching { scheduleDailyCheck(this) }
        runCatching { Alerts.ensureChannel(this) }
        val isRtl = Store.lang(this) != "en"
        window.decorView.layoutDirection =
            if (isRtl) View.LAYOUT_DIRECTION_RTL else View.LAYOUT_DIRECTION_LTR
        com.eslam.awraqi.theme.ThemeMode = Store.themeMode(this)
        setContent {
            AwraqiTheme {
                LaunchedEffect(com.eslam.awraqi.theme.IsNight) {
                    val night = com.eslam.awraqi.theme.IsNight
                    runCatching {
                        val ctrl = androidx.core.view.WindowCompat.getInsetsController(window, window.decorView)
                        ctrl.isAppearanceLightStatusBars = !night
                        ctrl.isAppearanceLightNavigationBars = !night
                        val bg = if (night) 0xFF0E1513.toInt() else 0xFFF6F4EF.toInt()
                        window.statusBarColor = bg
                        window.navigationBarColor = bg
                    }
                }
                LaunchedEffect(Unit) {
                    delay(600)
                    keepSplash = false
                }
                App()
            }
        }
    }
}

/* ===================== أدوات ===================== */
