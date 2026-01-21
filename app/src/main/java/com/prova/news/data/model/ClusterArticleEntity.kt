package com.prova.news.data.model

import androidx.room.Entity

@Entity(tableName = "cluster_articles", primaryKeys = ["clusterId", "articleId"])
data class ClusterArticleEntity(
    val clusterId: Long,
    val articleId: Long
)
