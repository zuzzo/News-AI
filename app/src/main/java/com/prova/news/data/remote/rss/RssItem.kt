package com.prova.news.data.remote.rss

data class RssItem(
    val title: String,
    val link: String,
    val description: String?,
    val publishedAt: Long?
)
