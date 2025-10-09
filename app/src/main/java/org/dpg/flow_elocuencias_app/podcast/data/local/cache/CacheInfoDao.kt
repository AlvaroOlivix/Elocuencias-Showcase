package org.dpg.flow_elocuencias_app.podcast.data.local.cache

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface CacheInfoDao {

    @Query("SELECT lastUpdated FROM cache_info WHERE tableKey = :tableKey LIMIT 1")
    suspend fun getLastUpdated(tableKey: String): Long?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCacheInfo(cacheInfo: CacheInfoEntity)
}
