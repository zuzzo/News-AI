package com.prova.news.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sources")
data class SourceEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val externalId: String?,
    val name: String,
    val siteUrl: String,
    val rssUrl: String?,
    val countryCode: String?,
    val languageCode: String?,
    val category: String?,
    val isEnabled: Boolean,
    val isDiscovered: Boolean,
    val discoveryProvider: String?,
    val rssStatus: String,
    val rssCheckedAt: Long?,
    val rssLastError: String?,
    val lastCheckedAt: Long?
)
