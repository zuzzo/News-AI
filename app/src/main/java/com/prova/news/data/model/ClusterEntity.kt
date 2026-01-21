package com.prova.news.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "clusters")
data class ClusterEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val categoryId: Long?,
    val title: String,
    val createdAt: Long,
    val articleCount: Int,
    val keyTerms: String?
)
