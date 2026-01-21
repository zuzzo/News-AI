package com.prova.news.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.prova.news.ui.screens.digest.DigestScreen
import com.prova.news.ui.screens.scan.ScanScreen
import com.prova.news.ui.screens.settings.SettingsScreen
import com.prova.news.ui.screens.sources.SourcesScreen
import com.prova.news.ui.screens.summary.SummaryScreen

object Routes {
    const val Scan = "scan"
    const val Sources = "sources"
    const val Digest = "digest"
    const val Summary = "summary"
    const val Settings = "settings"
}

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Routes.Scan) {
        composable(Routes.Scan) { ScanScreen() }
        composable(Routes.Sources) { SourcesScreen() }
        composable(Routes.Digest) { DigestScreen() }
        composable(Routes.Summary) { SummaryScreen() }
        composable(Routes.Settings) { SettingsScreen() }
    }
}
