package com.prova.news.data.remote.newsapi

data class NewsApiSource(
    val id: String,
    val name: String,
    val url: String,
    val category: String?,
    val language: String?,
    val country: String?
)
