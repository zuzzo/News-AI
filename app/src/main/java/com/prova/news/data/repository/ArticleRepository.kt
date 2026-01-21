package com.prova.news.data.repository

import com.prova.news.data.local.dao.ArticleDao
import com.prova.news.data.model.ArticleEntity

class ArticleRepository(private val articleDao: ArticleDao) {
    suspend fun upsertAll(items: List<ArticleEntity>) {
        articleDao.insertAll(items)
    }

    suspend fun getBySource(sourceId: Long): List<ArticleEntity> = articleDao.getBySource(sourceId)

    suspend fun deleteById(id: Long) {
        articleDao.deleteById(id)
    }
}
