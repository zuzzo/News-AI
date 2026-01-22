package com.prova.news.ui.screens.scan

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.prova.news.data.remote.newsapi.NewsApiService
import com.prova.news.data.remote.rss.RssResolver
import com.prova.news.data.repository.RepositoryProvider
import com.prova.news.domain.usecase.FetchRssArticlesUseCase
import com.prova.news.domain.usecase.ScanSourcesUseCase
import com.prova.news.data.remote.rss.RssClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ScanViewModel(private val repositoryProvider: RepositoryProvider) : ViewModel() {
    data class UiState(
        val isLoading: Boolean = false,
        val error: String? = null,
        val results: List<ScanResult> = emptyList(),
        val ingestCount: Int? = null
    )

    data class ScanResult(
        val id: Long,
        val name: String,
        val siteUrl: String,
        val rssUrl: String?,
        val isEnabled: Boolean
    )

    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState

    fun scan(apiKey: String, country: String?, language: String?, category: String?) {
        _uiState.update { it.copy(isLoading = true, error = null, ingestCount = null) }
        viewModelScope.launch {
            try {
                val useCase = ScanSourcesUseCase(
                    newsApiService = NewsApiService(),
                    rssResolver = RssResolver(),
                    sourceRepository = repositoryProvider.sources
                )
                val sources = withContext(Dispatchers.IO) {
                    useCase.execute(
                        ScanSourcesUseCase.Params(
                            apiKey = apiKey,
                            country = country,
                            language = language,
                            category = category
                        )
                    )
                }
                val results = withContext(Dispatchers.IO) {
                    repositoryProvider.sources.upsertAll(sources)
                    val externalIds = sources.mapNotNull { it.externalId }.toSet()
                    repositoryProvider.sources.getAll()
                        .filter { it.externalId != null && externalIds.contains(it.externalId) }
                        .map {
                            ScanResult(
                                id = it.id,
                                name = it.name,
                                siteUrl = it.siteUrl,
                                rssUrl = it.rssUrl,
                                isEnabled = it.isEnabled
                            )
                        }
                }
                _uiState.update { it.copy(isLoading = false, results = results) }
            } catch (ex: Exception) {
                _uiState.update { it.copy(isLoading = false, error = ex.message ?: "Errore") }
            }
        }
    }

    fun ingestEnabled() {
        _uiState.update { it.copy(isLoading = true, error = null, ingestCount = null) }
        viewModelScope.launch {
            try {
                val useCase = FetchRssArticlesUseCase(
                    rssClient = RssClient(),
                    articleRepository = repositoryProvider.articles,
                    sourceRepository = repositoryProvider.sources
                )
                val inserted = withContext(Dispatchers.IO) {
                    useCase.executeEnabledSources()
                }
                _uiState.update { it.copy(isLoading = false, ingestCount = inserted) }
            } catch (ex: Exception) {
                _uiState.update { it.copy(isLoading = false, error = ex.message ?: "Errore") }
            }
        }
    }

    fun toggleEnabled(id: Long, enabled: Boolean) {
        viewModelScope.launch(Dispatchers.IO) {
            val all = repositoryProvider.sources.getAll()
            val item = all.firstOrNull { it.id == id } ?: return@launch
            repositoryProvider.sources.update(item.copy(isEnabled = enabled))
        }
    }

    class Factory(private val repositoryProvider: RepositoryProvider) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return ScanViewModel(repositoryProvider) as T
        }
    }
}
