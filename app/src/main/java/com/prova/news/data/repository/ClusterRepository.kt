package com.prova.news.data.repository

import com.prova.news.data.local.dao.ClusterDao
import com.prova.news.data.model.ClusterArticleEntity
import com.prova.news.data.model.ClusterEntity

class ClusterRepository(private val clusterDao: ClusterDao) {
    suspend fun replaceAll(clusters: List<ClusterEntity>, links: List<ClusterArticleEntity>) {
        clusterDao.clearAll()
        if (clusters.isNotEmpty()) {
            clusterDao.insertClusters(clusters)
        }
        if (links.isNotEmpty()) {
            clusterDao.insertClusterArticles(links)
        }
    }

    suspend fun getAll(): List<ClusterEntity> = clusterDao.getAll()
}
