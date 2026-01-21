package com.prova.news.data.repository

import com.prova.news.data.local.dao.SourceDao
import com.prova.news.data.model.SourceEntity

class SourceRepository(private val sourceDao: SourceDao) {
    suspend fun getAll(): List<SourceEntity> = sourceDao.getAll()

    suspend fun getEnabled(): List<SourceEntity> = sourceDao.getEnabled()

    suspend fun getByExternalId(externalId: String): SourceEntity? = sourceDao.getByExternalId(externalId)

    suspend fun upsert(item: SourceEntity): Long = sourceDao.insert(item)

    suspend fun upsertAll(items: List<SourceEntity>) {
        sourceDao.insertAll(items)
    }

    suspend fun update(item: SourceEntity) {
        sourceDao.update(item)
    }

    suspend fun deleteById(id: Long) {
        sourceDao.deleteById(id)
    }
}
