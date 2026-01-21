package com.prova.news.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.prova.news.data.model.SourceEntity

@Dao
interface SourceDao {
    @Query("SELECT * FROM sources ORDER BY name")
    suspend fun getAll(): List<SourceEntity>

    @Query("SELECT * FROM sources WHERE isEnabled = 1 ORDER BY name")
    suspend fun getEnabled(): List<SourceEntity>

    @Query("SELECT * FROM sources WHERE externalId = :externalId LIMIT 1")
    suspend fun getByExternalId(externalId: String): SourceEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<SourceEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: SourceEntity): Long

    @Update
    suspend fun update(item: SourceEntity)

    @Query("DELETE FROM sources WHERE id = :id")
    suspend fun deleteById(id: Long)
}
