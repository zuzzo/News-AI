package com.prova.news.data.repository

import com.prova.news.data.local.dao.CostUsageDao
import com.prova.news.data.model.CostUsageEntity

class CostRepository(private val costUsageDao: CostUsageDao) {
    suspend fun getByDate(date: String): CostUsageEntity? = costUsageDao.getByDate(date)

    suspend fun upsert(item: CostUsageEntity): Long = costUsageDao.insert(item)
}
