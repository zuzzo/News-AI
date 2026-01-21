package com.prova.news.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "summaries")
data class SummaryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val clusterId: Long,
    val lengthLevel: String,
    val languageCode: String,
    val text: String,
    val createdAt: Long,
    val sourceCount: Int
)
