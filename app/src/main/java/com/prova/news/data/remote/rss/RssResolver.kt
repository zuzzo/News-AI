package com.prova.news.data.remote.rss

import okhttp3.OkHttpClient
import okhttp3.Request

class RssResolver(private val client: OkHttpClient = OkHttpClient()) {
    private val commonPaths = listOf(
        "/rss",
        "/rss.xml",
        "/feed",
        "/feed.xml",
        "/atom.xml",
        "/feeds/posts/default",
        "/index.xml"
    )

    fun resolveRssUrl(siteUrl: String): String? {
        val normalized = siteUrl.trimEnd('/')
        val linkRss = findRssLinkInHtml(normalized)
        if (linkRss != null) return linkRss

        for (path in commonPaths) {
            val candidate = normalized + path
            if (isRss(candidate)) return candidate
        }
        return null
    }

    private fun findRssLinkInHtml(siteUrl: String): String? {
        val request = Request.Builder()
            .url(siteUrl)
            .header("User-Agent", "NewsApp/1.0")
            .build()
        client.newCall(request).execute().use { response ->
            if (!response.isSuccessful) return null
            val body = response.body?.string().orEmpty()
            val regex = Regex("<link[^>]+rel=\"alternate\"[^>]+>", RegexOption.IGNORE_CASE)
            val match = regex.find(body) ?: return null
            val tag = match.value
            val typeMatch = Regex("type=\"([^\"]+)\"", RegexOption.IGNORE_CASE).find(tag)
            val hrefMatch = Regex("href=\"([^\"]+)\"", RegexOption.IGNORE_CASE).find(tag)
            val type = typeMatch?.groupValues?.getOrNull(1).orEmpty()
            val href = hrefMatch?.groupValues?.getOrNull(1).orEmpty()
            if (href.isBlank()) return null
            if (!type.contains("rss") && !type.contains("atom")) return null
            return if (href.startsWith("http")) href else siteUrl.trimEnd('/') + "/" + href.trimStart('/')
        }
    }

    private fun isRss(url: String): Boolean {
        val request = Request.Builder()
            .url(url)
            .header("User-Agent", "NewsApp/1.0")
            .build()
        client.newCall(request).execute().use { response ->
            if (!response.isSuccessful) return false
            val contentType = response.header("Content-Type").orEmpty().lowercase()
            if (!contentType.contains("xml") && !contentType.contains("rss") && !contentType.contains("atom")) {
                return false
            }
            val body = response.body?.string().orEmpty().lowercase()
            return body.contains("<rss") || body.contains("<feed")
        }
    }
}
