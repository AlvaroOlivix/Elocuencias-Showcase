package org.dpg.flow_elocuencias_app.feature.channel.data

import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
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
const val CACHE_DURATION_CHANNELS = 2 * 24 * 60 * 60 * 1000L

@Single
class ChannelDataRepository(
    private val remoteDataSource: ChannelRemoteDataSource,
    private val localDataSource: DbChannelLocalDataSource,
    private val cacheData: CacheInfoDataSource
) : ChannelRepository {
    private var allChannelsLoaded = false

    override suspend fun getChannels(onPageLoaded: (List<Channel>) -> Unit): List<Channel> {
        val local = localDataSource.getChannels()
        if (local.isNotEmpty()) {
            val lastUpdated = cacheData.getLastUpdated(TABLE_KEY_CHANNELS) ?: 0L
            val now = System.currentTimeMillis()
            val cacheValid = (now - lastUpdated) < CACHE_DURATION_CHANNELS
            if (cacheValid) {
                Log.d("ChannelRepo", "Cache válido. Cargando desde Room (${local.size} canales)")
                onPageLoaded(local)
                return local
            } else {
                Log.d("ChannelRepo", "Cache expirado. Debe actualizarse desde remoto.")
            }
        }
        val (firstPage, totalPages) = remoteDataSource.fetchChannels(
            page = 1, perPage = PAGE_SIZE_C
        )
        localDataSource.saveAll(firstPage)
        updateCacheTimestamp()
        onPageLoaded(firstPage)
        if (totalPages != null && totalPages > 1) {
            preloadRemainingPages(totalPages, onPageLoaded)
        }
        return firstPage
    }

    private fun preloadRemainingPages(
        totalPages: Int, onPageLoaded: (List<Channel>) -> Unit
    ) {
        CoroutineScope(Dispatchers.IO).launch {
            for (page in 2..totalPages) {
                try {
                    val (channels, _) = remoteDataSource.fetchChannels(
                        page = page, perPage = PAGE_SIZE_C
                    )
                    if (channels.isEmpty()) break
                    localDataSource.saveAll(channels)
                    onPageLoaded(channels)
                } catch (e: Exception) {
                    Log.e("ChannelRepo", "Error preload página $page: ${e.message}")
                    break
                }
            }
            allChannelsLoaded = true
            updateCacheTimestamp()
        }
    }

    private suspend fun updateCacheTimestamp() {
        val now = System.currentTimeMillis()
        val cacheInfo = CacheInfo(
            tableKey = TABLE_KEY_CHANNELS, lastUpdated = now
        )
        cacheData.insertCacheInfo(cacheInfo)
    }

    override suspend fun loadNextPage(currentSize: Int): List<Channel> {
        return localDataSource.getChannels()
    }

    override suspend fun getChannelById(id: Int): Channel = localDataSource.getChannelById(id)

    override suspend fun searchChannels(query: String): List<Channel> =
        localDataSource.searchChannels(query)
}
