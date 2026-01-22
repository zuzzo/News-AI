package com.prova.news.data.remote.rss

import android.util.Xml
import okhttp3.OkHttpClient
import okhttp3.Request
import org.xmlpull.v1.XmlPullParser
import java.io.StringReader
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.TimeZone

class RssClient(private val client: OkHttpClient = OkHttpClient()) {
    fun fetchItems(rssUrl: String): List<RssItem> {
        val request = Request.Builder()
            .url(rssUrl)
            .header("User-Agent", "NewsApp/1.0")
            .build()

        client.newCall(request).execute().use { response ->
            if (!response.isSuccessful) {
                throw IllegalStateException("RSS error: ${response.code}")
            }
            val body = response.body?.string().orEmpty()
            return parseItems(body)
        }
    }

    private fun parseItems(xml: String): List<RssItem> {
        val parser = Xml.newPullParser()
        parser.setInput(StringReader(xml))

        val items = ArrayList<RssItem>()
        var eventType = parser.eventType

        var inItem = false
        var inEntry = false
        var title: String? = null
        var link: String? = null
        var description: String? = null
        var publishedAt: Long? = null

        fun resetCurrent() {
            title = null
            link = null
            description = null
            publishedAt = null
        }

        while (eventType != XmlPullParser.END_DOCUMENT) {
            when (eventType) {
                XmlPullParser.START_TAG -> {
                    val name = parser.name.lowercase(Locale.US)
                    when (name) {
                        "item" -> {
                            inItem = true
                            resetCurrent()
                        }
                        "entry" -> {
                            inEntry = true
                            resetCurrent()
                        }
                        "title" -> if (inItem || inEntry) {
                            title = readText(parser).takeIf { it.isNotBlank() } ?: title
                        }
                        "link" -> if (inItem || inEntry) {
                            val href = parser.getAttributeValue(null, "href")
                            link = (href ?: readText(parser)).takeIf { it.isNotBlank() } ?: link
                        }
                        "description", "summary", "content" -> if (inItem || inEntry) {
                            val text = readText(parser).takeIf { it.isNotBlank() }
                            if (description.isNullOrBlank() && text != null) {
                                description = text
                            }
                        }
                        "pubdate", "published", "updated" -> if (inItem || inEntry) {
                            val text = readText(parser).takeIf { it.isNotBlank() }
                            if (publishedAt == null && text != null) {
                                publishedAt = parseDate(text)
                            }
                        }
                    }
                }
                XmlPullParser.END_TAG -> {
                    val name = parser.name.lowercase(Locale.US)
                    if (name == "item" && inItem) {
                        val item = buildItem(title, link, description, publishedAt)
                        if (item != null) items.add(item)
                        inItem = false
                    } else if (name == "entry" && inEntry) {
                        val item = buildItem(title, link, description, publishedAt)
                        if (item != null) items.add(item)
                        inEntry = false
                    }
                }
            }
            eventType = parser.next()
        }

        return items
    }

    private fun buildItem(
        title: String?,
        link: String?,
        description: String?,
        publishedAt: Long?
    ): RssItem? {
        val safeTitle = title?.trim().orEmpty()
        val safeLink = link?.trim().orEmpty()
        if (safeTitle.isBlank() || safeLink.isBlank()) return null
        return RssItem(
            title = safeTitle,
            link = safeLink,
            description = description?.trim(),
            publishedAt = publishedAt
        )
    }

    private fun readText(parser: XmlPullParser): String {
        var result = ""
        if (parser.next() == XmlPullParser.TEXT) {
            result = parser.text ?: ""
            parser.nextTag()
        }
        return result
    }

    private fun parseDate(value: String): Long? {
        val trimmed = value.trim()
        val formats = listOf(
            "EEE, dd MMM yyyy HH:mm:ss Z",
            "EEE, dd MMM yyyy HH:mm Z",
            "yyyy-MM-dd'T'HH:mm:ss'Z'",
            "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'",
            "yyyy-MM-dd'T'HH:mm:ssZ",
            "yyyy-MM-dd'T'HH:mm:ss.SSSZ"
        )
        for (format in formats) {
            try {
                val sdf = SimpleDateFormat(format, Locale.US)
                if (format.endsWith("'Z'")) {
                    sdf.timeZone = TimeZone.getTimeZone("UTC")
                }
                return sdf.parse(trimmed)?.time
            } catch (_: ParseException) {
                // Try next format.
            }
        }
        return null
    }
}
