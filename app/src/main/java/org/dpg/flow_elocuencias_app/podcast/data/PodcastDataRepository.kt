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


const val MAX_PODCASTS = 1000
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
        val threeDaysMillis = 3 * 24 * 60 * 60 * 1000L
        Log.d("PodcastRepository", "Last update: $lastUpdate, now: $now")

        if (now - lastUpdate > threeDaysMillis) {
            Log.d("PodcastRepository", "Cache expired, fetching from remote")
            try {
                val fetched = remoteDataSource.fetchAllPodcasts(page = 1, perPage = PAGE_SIZE)
                val localIds = local.map { it.id }.toSet()
                val newPodcasts = fetched.filter { !localIds.contains(it.id) }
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
            Log.d("PodcastRepository", "Cache is still valid, using local podcasts")
        }
        return cachedPodcasts
    }

    private fun preloadRemainingPodcastsAsync() {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                Log.d("PodcastRepository", "Preloading remaining podcasts...")
                val local = localDataSource.getAll()
                val localIds = local.map { it.id }.toSet()

                for (page in 2..(MAX_PODCASTS / PAGE_SIZE)) {
                    val fetched = remoteDataSource.fetchAllPodcasts(page, PAGE_SIZE)
                    val newItems = fetched.filter { it.id !in localIds }
                    if (newItems.isEmpty()) break

                    localDataSource.saveAll(newItems)
                    Log.d("PodcastRepository", "Saved ${newItems.size} podcasts from page $page")
                }

                cacheInfoDataSource.insertCacheInfo(
                    CacheInfo("podcast_list", System.currentTimeMillis())
                )

                Log.d("PodcastRepository", "Finished preloading all podcasts")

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
        localDataSource.getPodcastById(id)?.let { return it }
        Log.d("PodcastRepository", "Fetching podcast from remote:")
        return remoteDataSource.fetchPodcastById(id)
    }

    override suspend fun updateRecentPodcasts(limit: Int) {
        try {
            val latest = remoteDataSource.fetchLatestPodcasts(limit)
            val local = localDataSource.getAll()

            val newPodcasts = latest.filter { fetched ->
                local.none { it.id == fetched.id }
            }
            if (newPodcasts.isNotEmpty()) {
                cachedPodcasts = (newPodcasts + local).take(1000)
                localDataSource.saveAll(newPodcasts)
            }
        } catch (e: Exception) {
            Log.e("PodcastRepository", "Error updating recent podcasts", e)
        }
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
}
