package com.prova.news.data.repository

import com.prova.news.data.local.dao.SummaryDao
import com.prova.news.data.model.SummaryEntity

class SummaryRepository(private val summaryDao: SummaryDao) {
    suspend fun getByCluster(clusterId: Long, lengthLevel: String, languageCode: String): SummaryEntity? {
        return summaryDao.getByCluster(clusterId, lengthLevel, languageCode)
    }

    suspend fun upsert(item: SummaryEntity): Long = summaryDao.insert(item)
}
