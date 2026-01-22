package com.prova.news.domain.usecase

import com.prova.news.data.model.ArticleEntity
import com.prova.news.data.model.SourceEntity
import com.prova.news.data.remote.rss.RssClient
import com.prova.news.data.repository.ArticleRepository
import com.prova.news.data.repository.SourceRepository
import java.security.MessageDigest

class FetchRssArticlesUseCase(
    private val rssClient: RssClient,
    private val articleRepository: ArticleRepository,
    private val sourceRepository: SourceRepository
) {
    data class Params(
        val sources: List<SourceEntity>
    )

    suspend fun execute(params: Params): Int {
        var insertedCount = 0
        for (source in params.sources) {
            val rssUrl = source.rssUrl ?: continue
            val items = rssClient.fetchItems(rssUrl)
            if (items.isEmpty()) continue

            val existingHashes = articleRepository.getBySource(source.id).map { it.hash }.toHashSet()
            val newItems = items.filter { item ->
                val hash = hashFor(item.title, item.link)
                !existingHashes.contains(hash)
            }
            if (newItems.isEmpty()) continue

            val entities = newItems.map { item ->
                ArticleEntity(
                    sourceId = source.id,
                    title = item.title,
                    description = item.description,
                    url = item.link,
                    publishedAt = item.publishedAt,
                    categoryId = null,
                    languageCode = source.languageCode,
                    hash = hashFor(item.title, item.link)
                )
            }
            articleRepository.upsertAll(entities)
            insertedCount += entities.size
        }

        return insertedCount
    }

    suspend fun executeEnabledSources(): Int {
        val enabled = sourceRepository.getEnabled()
        return execute(Params(enabled))
    }

    private fun hashFor(title: String, link: String): String {
        val value = "$title|$link"
        val digest = MessageDigest.getInstance("SHA-256").digest(value.toByteArray())
        return digest.joinToString("") { "%02x".format(it) }
    }
}
