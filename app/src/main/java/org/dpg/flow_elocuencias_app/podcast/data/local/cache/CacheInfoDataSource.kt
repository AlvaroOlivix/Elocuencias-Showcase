package org.dpg.flow_elocuencias_app.podcast.data.local.cache

import org.koin.core.annotation.Single

@Single
class CacheInfoDataSource(private val cacheInfoDao: CacheInfoDao) {
    suspend fun getLastUpdated(tableKey: String): Long? {
        return cacheInfoDao.getLastUpdated(tableKey)
    }

    suspend fun insertCacheInfo(cacheInfo: CacheInfo) {
        cacheInfoDao.insertCacheInfo(cacheInfo.toEntity())
    }
}