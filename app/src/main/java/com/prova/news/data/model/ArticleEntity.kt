package com.prova.news.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "articles")
data class ArticleEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val sourceId: Long,
    val title: String,
    val description: String?,
    val url: String,
    val publishedAt: Long?,
    val categoryId: Long?,
    val languageCode: String?,
    val hash: String
)
