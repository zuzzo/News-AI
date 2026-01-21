package com.prova.news.domain.usecase

import com.prova.news.data.model.SourceEntity
import com.prova.news.data.remote.newsapi.NewsApiService
import com.prova.news.data.remote.rss.RssResolver
import com.prova.news.data.repository.SourceRepository

class ScanSourcesUseCase(
    private val newsApiService: NewsApiService,
    private val rssResolver: RssResolver,
    private val sourceRepository: SourceRepository
) {
    data class Params(
        val apiKey: String,
        val country: String?,
        val language: String?,
        val category: String?
    )

    suspend fun execute(params: Params): List<SourceEntity> {
        val sources = newsApiService.fetchSources(
            apiKey = params.apiKey,
            country = params.country,
            language = params.language,
            category = params.category
        )

        return sources.map { source ->
            val existing = sourceRepository.getByExternalId(source.id)
            val rssUrl = existing?.rssUrl ?: rssResolver.resolveRssUrl(source.url)
            SourceEntity(
                id = existing?.id ?: 0,
                externalId = source.id,
                name = source.name,
                siteUrl = source.url,
                rssUrl = rssUrl,
                countryCode = source.country,
                languageCode = source.language,
                category = source.category,
                isEnabled = existing?.isEnabled ?: false,
                isDiscovered = true,
                discoveryProvider = "newsapi",
                rssStatus = if (rssUrl == null) "failed" else "ok",
                rssCheckedAt = System.currentTimeMillis(),
                rssLastError = if (rssUrl == null) "not found" else null,
                lastCheckedAt = System.currentTimeMillis()
            )
        }
    }
}
