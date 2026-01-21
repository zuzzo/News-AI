package com.prova.news.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.prova.news.data.model.CostUsageEntity

@Dao
interface CostUsageDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: CostUsageEntity): Long

    @Query("SELECT * FROM cost_usage WHERE date = :date LIMIT 1")
    suspend fun getByDate(date: String): CostUsageEntity?
}
