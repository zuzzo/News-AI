package com.prova.news.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_prefs")
data class UserPrefsEntity(
    @PrimaryKey val id: Long = 1,
    val outputLanguage: String,
    val countriesCsv: String,
    val selectedCategoriesCsv: String,
    val itemsPerCategory: Int,
    val summaryLengthDefault: String,
    val dailyBudgetLimit: Double,
    val monthlyBudgetLimit: Double,
    val softCapEnabled: Boolean
)
