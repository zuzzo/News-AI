package com.prova.news.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.prova.news.data.model.UserPrefsEntity

@Dao
interface UserPrefsDao {
    @Query("SELECT * FROM user_prefs WHERE id = 1 LIMIT 1")
    suspend fun get(): UserPrefsEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(item: UserPrefsEntity)
}
