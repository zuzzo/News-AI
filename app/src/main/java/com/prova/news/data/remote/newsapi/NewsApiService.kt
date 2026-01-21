package com.prova.news.data.remote.newsapi

import okhttp3.HttpUrl
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject

class NewsApiService(private val client: OkHttpClient = OkHttpClient()) {
    fun fetchSources(apiKey: String, country: String?, language: String?, category: String?): List<NewsApiSource> {
        val urlBuilder = HttpUrl.Builder()
            .scheme("https")
            .host("newsapi.org")
            .addPathSegment("v2")
            .addPathSegment("top-headlines")
            .addPathSegment("sources")

        if (!country.isNullOrBlank()) urlBuilder.addQueryParameter("country", country)
        if (!language.isNullOrBlank()) urlBuilder.addQueryParameter("language", language)
        if (!category.isNullOrBlank()) urlBuilder.addQueryParameter("category", category)

        val url = urlBuilder.build()
        val request = Request.Builder()
            .url(url)
            .addHeader("X-Api-Key", apiKey)
            .build()

        client.newCall(request).execute().use { response ->
            if (!response.isSuccessful) {
                throw IllegalStateException("NewsAPI error: ${response.code}")
            }
            val body = response.body?.string().orEmpty()
            val json = JSONObject(body)
            val status = json.optString("status")
            if (status != "ok") {
                val message = json.optString("message", "unknown error")
                throw IllegalStateException("NewsAPI error: $message")
            }
            val sourcesJson = json.optJSONArray("sources") ?: return emptyList()
            val result = ArrayList<NewsApiSource>(sourcesJson.length())
            for (i in 0 until sourcesJson.length()) {
                val item = sourcesJson.getJSONObject(i)
                val id = item.optString("id")
                val name = item.optString("name")
                val urlValue = item.optString("url")
                if (id.isBlank() || name.isBlank() || urlValue.isBlank()) continue
                result.add(
                    NewsApiSource(
                        id = id,
                        name = name,
                        url = urlValue,
                        category = item.optString("category"),
                        language = item.optString("language"),
                        country = item.optString("country")
                    )
                )
            }
            return result
        }
    }
}
