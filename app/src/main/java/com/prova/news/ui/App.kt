package com.prova.news.ui

import androidx.compose.runtime.Composable
import com.prova.news.ui.navigation.NavGraph
import com.prova.news.ui.theme.NewsTheme

@Composable
fun NewsApp() {
    NewsTheme {
        NavGraph()
    }
}
