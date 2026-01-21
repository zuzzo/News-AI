package com.prova.news.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.prova.news.data.model.ClusterArticleEntity
import com.prova.news.data.model.ClusterEntity

@Dao
interface ClusterDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertClusters(items: List<ClusterEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertClusterArticles(items: List<ClusterArticleEntity>)

    @Query("SELECT * FROM clusters ORDER BY createdAt DESC")
    suspend fun getAll(): List<ClusterEntity>

    @Query("DELETE FROM clusters")
    suspend fun clearAll()
}
