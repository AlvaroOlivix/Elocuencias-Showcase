package org.dpg.flow_elocuencias_app.podcast.data

import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.dpg.flow_elocuencias_app.podcast.data.local.DbPodcastDataSource
import org.dpg.flow_elocuencias_app.podcast.data.local.cache.CacheInfo
import org.dpg.flow_elocuencias_app.podcast.data.local.cache.CacheInfoDataSource
import org.dpg.flow_elocuencias_app.podcast.data.remote.PodcastDataSource
import org.dpg.flow_elocuencias_app.podcast.domain.Podcast
import org.dpg.flow_elocuencias_app.podcast.domain.PodcastRepository
import org.koin.core.annotation.Single


const val MAX_PODCASTS = 4000
const val PAGE_SIZE = 100

@Single
class PodcastDataRepository(
    private val remoteDataSource: PodcastDataSource,
    private val localDataSource: DbPodcastDataSource,
    private val cacheInfoDataSource: CacheInfoDataSource
) : PodcastRepository {

    private var cachedPodcasts: List<Podcast> = emptyList()

    override suspend fun getAllPodcasts(): List<Podcast> {
        val local = localDataSource.getAll()
        cachedPodcasts = local
        val lastUpdate = cacheInfoDataSource.getLastUpdated("podcast_list") ?: 0L
        val now = System.currentTimeMillis()
        val cacheExpiration = 15 * 60 * 1000L
        if (now - lastUpdate > cacheExpiration) {
            Log.d("PodcastCache", "Cache EXPIRADO → cargando podcasts desde remoto")
            try {
                val fetched = remoteDataSource.fetchAllPodcasts(page = 1, perPage = PAGE_SIZE)
                val localIds = local.map { it.id }.toSet()
                val newPodcasts = fetched.filter { it.id !in localIds }
                if (newPodcasts.isNotEmpty()) {
                    localDataSource.saveAll(newPodcasts)
                    cachedPodcasts = (newPodcasts + local).take(MAX_PODCASTS)
                    cacheInfoDataSource.insertCacheInfo(CacheInfo("podcast_list", now))
                }
                preloadRemainingPodcastsAsync()
            } catch (e: Exception) {
                Log.e("PodcastRepository", "Error fetching podcasts from remote", e)
            }
        } else {
            Log.d("PodcastCache", "Cache VÁLIDO → usando datos locales")
        }
        return cachedPodcasts
    }

    private fun preloadRemainingPodcastsAsync() {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val local = localDataSource.getAll()
                val localIds = local.map { it.id }.toSet()
                for (page in 2..(MAX_PODCASTS / PAGE_SIZE)) {
                    val fetched = remoteDataSource.fetchAllPodcasts(page, PAGE_SIZE)
                    val newItems = fetched.filter { it.id !in localIds }
                    if (newItems.isEmpty()) break

                    localDataSource.saveAll(newItems)
                }
                cacheInfoDataSource.insertCacheInfo(
                    CacheInfo("podcast_list", System.currentTimeMillis())
                )
            } catch (e: Exception) {
                Log.e("PodcastRepository", "Error preloading podcasts", e)
            }
        }
    }

    override suspend fun getRecentPodcasts(limit: Int): List<Podcast> {
        val all = getAllPodcasts()
        return all.sortedByDescending { it.date }.take(limit)
    }

    override suspend fun getPodcastById(id: Int): Podcast {
        cachedPodcasts.firstOrNull { it.id == id }?.let { return it }
        return localDataSource.getPodcastById(id)
    }

    override suspend fun getRecommendedPodcasts(): List<Podcast> {
        val recommended = localDataSource.getRecommendedPodcasts()
        if (recommended.isEmpty()) {
            val all = localDataSource.getAll()
            val random20 = all.shuffled().take(20).map { it.id }
            localDataSource.markAsRecommended(random20)
            return localDataSource.getRecommendedPodcasts()
        }
        return recommended
    }

    override suspend fun searchPodcasts(query: String): List<Podcast> {
        return localDataSource.searchPodcasts(query)
    }

    override suspend fun getPodcastByChannel(channelId: Int): List<Podcast> {
        val all = localDataSource.getAll()
        return all.filter { it.channelIdList.contains(channelId) }
    }

    override suspend fun resolveAudioUrl(mediaId: Int): String? {
        return getAudioUrl(mediaId)
    }
    suspend fun getAudioUrl(mediaId: Int): String? {
        val response = remoteDataSource.fetchMedia(mediaId)
        return response.body()?.sourceUrl
    }
}

