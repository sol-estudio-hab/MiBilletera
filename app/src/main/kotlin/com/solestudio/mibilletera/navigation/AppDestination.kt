package com.solestudio.mibilletera.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector
import com.solestudio.mibilletera.R

enum class AppDestination(val route: String, val labelRes: Int, val icon: ImageVector) {
    CAPTURE("capture", R.string.nav_capture, Icons.Filled.Mic),
    DASHBOARD("dashboard", R.string.nav_dashboard, Icons.Filled.BarChart),
    HISTORY("history", R.string.nav_history, Icons.Filled.History),
    SETTINGS("settings", R.string.nav_settings, Icons.Filled.Settings),
}
