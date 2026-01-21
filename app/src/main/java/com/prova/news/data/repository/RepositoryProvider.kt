package com.prova.news.data.repository

import android.content.Context
import com.prova.news.data.local.db.DatabaseProvider

class RepositoryProvider(context: Context) {
    private val db = DatabaseProvider.getInstance(context)

    val sources = SourceRepository(db.sourceDao())
    val articles = ArticleRepository(db.articleDao())
    val clusters = ClusterRepository(db.clusterDao())
    val summaries = SummaryRepository(db.summaryDao())
    val userPrefs = UserPrefsRepository(db.userPrefsDao())
    val costs = CostRepository(db.costUsageDao())
}
