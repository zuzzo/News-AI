package com.prova.news.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.prova.news.data.model.SummaryEntity

@Dao
interface SummaryDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: SummaryEntity): Long

    @Query("SELECT * FROM summaries WHERE clusterId = :clusterId AND lengthLevel = :lengthLevel AND languageCode = :languageCode LIMIT 1")
    suspend fun getByCluster(clusterId: Long, lengthLevel: String, languageCode: String): SummaryEntity?
}
