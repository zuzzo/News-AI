package com.prova.news.data.repository

import com.prova.news.data.local.dao.UserPrefsDao
import com.prova.news.data.model.UserPrefsEntity

class UserPrefsRepository(private val userPrefsDao: UserPrefsDao) {
    suspend fun get(): UserPrefsEntity? = userPrefsDao.get()

    suspend fun upsert(item: UserPrefsEntity) {
        userPrefsDao.upsert(item)
    }
}
