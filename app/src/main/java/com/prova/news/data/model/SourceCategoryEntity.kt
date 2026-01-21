package com.prova.news.data.model

import androidx.room.Entity

@Entity(tableName = "source_categories", primaryKeys = ["sourceId", "categoryId"])
data class SourceCategoryEntity(
    val sourceId: Long,
    val categoryId: Long
)
