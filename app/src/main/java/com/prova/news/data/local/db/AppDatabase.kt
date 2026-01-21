package com.prova.news.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.prova.news.data.local.dao.ArticleDao
import com.prova.news.data.local.dao.ClusterDao
import com.prova.news.data.local.dao.CostUsageDao
import com.prova.news.data.local.dao.SourceDao
import com.prova.news.data.local.dao.SummaryDao
import com.prova.news.data.local.dao.UserPrefsDao
import com.prova.news.data.model.ArticleEntity
import com.prova.news.data.model.ClusterArticleEntity
import com.prova.news.data.model.ClusterEntity
import com.prova.news.data.model.CostUsageEntity
import com.prova.news.data.model.SourceCategoryEntity
import com.prova.news.data.model.SourceEntity
import com.prova.news.data.model.SummaryEntity
import com.prova.news.data.model.UserPrefsEntity
import com.prova.news.data.model.CategoryEntity

@Database(
    entities = [
        SourceEntity::class,
        CategoryEntity::class,
        SourceCategoryEntity::class,
        ArticleEntity::class,
        ClusterEntity::class,
        ClusterArticleEntity::class,
        SummaryEntity::class,
        UserPrefsEntity::class,
        CostUsageEntity::class
    ],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun sourceDao(): SourceDao
    abstract fun articleDao(): ArticleDao
    abstract fun clusterDao(): ClusterDao
    abstract fun summaryDao(): SummaryDao
    abstract fun userPrefsDao(): UserPrefsDao
    abstract fun costUsageDao(): CostUsageDao
}
