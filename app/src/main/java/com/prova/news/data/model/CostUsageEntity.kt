package com.prova.news.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cost_usage")
data class CostUsageEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val date: String,
    val tokensIn: Long,
    val tokensOut: Long,
    val estimatedCost: Double
)
