package org.dpg.flow_elocuencias_app.feature.channel.data

import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch
import org.dpg.flow_elocuencias_app.feature.channel.data.local.room.DbChannelLocalDataSource
import org.dpg.flow_elocuencias_app.feature.channel.data.remote.ChannelRemoteDataSource
import org.dpg.flow_elocuencias_app.feature.channel.domain.Channel
import org.dpg.flow_elocuencias_app.feature.channel.domain.ChannelRepository
import org.dpg.flow_elocuencias_app.podcast.data.local.cache.CacheInfo
import org.dpg.flow_elocuencias_app.podcast.data.local.cache.CacheInfoDataSource
import org.koin.core.annotation.Single

const val PAGE_SIZE_C = 50
const val TABLE_KEY_CHANNELS = "channels"
const val CACHE_DURATION_CHANNELS = 60 * 60 * 1000L

@Single
class ChannelDataRepository(
    private val remoteDataSource: ChannelRemoteDataSource,
    private val localDataSource: DbChannelLocalDataSource,
    private val cacheData: CacheInfoDataSource
) : ChannelRepository {
    private var allChannelsLoaded = false
    override fun getChannels(): Flow<List<Channel>> = flow {
        val lastUpdated = cacheData.getLastUpdated(TABLE_KEY_CHANNELS) ?: 0L
        val now = System.currentTimeMillis()
        val cacheValid = (now - lastUpdated) < CACHE_DURATION_CHANNELS

        if (!cacheValid) {
            refreshChannelsFromRemote()
        }
        emitAll(localDataSource.getChannels())
    }

    suspend fun refreshChannelsFromRemote() {
        try {
            val (firstPage, totalPages) = remoteDataSource.fetchChannels(1, PAGE_SIZE_C)
            localDataSource.saveAll(firstPage)
            updateCacheTimestamp()
            if (totalPages != null && totalPages > 1) {
                preloadRemainingPages(totalPages)
            }
        } catch (e: Exception) {
            Log.e("ChannelRepo", "Error refrescando canales desde remoto: ${e.message}")
        }
    }

    private fun preloadRemainingPages(totalPages: Int) {
        CoroutineScope(Dispatchers.IO).launch {
            for (page in 2..totalPages) {
                try {
                    val (channels, _) = remoteDataSource.fetchChannels(page, PAGE_SIZE_C)
                    if (channels.isEmpty()) break
                    localDataSource.saveAll(channels)
                    Log.d(
                        "ChannelRepo",
                        "📥 Preload página $page: ${channels.size} canales guardados"
                    )
                } catch (e: Exception) {
                    Log.e("ChannelRepo", "Error preload página $page: ${e.message}")
                    break
                }
            }
            allChannelsLoaded = true
            updateCacheTimestamp()
            Log.d("ChannelRepo", "✅ Preload completado, allChannelsLoaded = true")
        }
    }

    private suspend fun updateCacheTimestamp() {
        cacheData.insertCacheInfo(CacheInfo(TABLE_KEY_CHANNELS, System.currentTimeMillis()))
    }

    override suspend fun getChannelById(id: Int): Channel =
        localDataSource.getChannelById(id)

    override fun searchChannels(query: String): Flow<List<Channel>> =
        localDataSource.searchChannels(query)

    override suspend fun loadNextPage(currentSize: Int): List<Channel> =
        localDataSource.getChannels().first()
}
