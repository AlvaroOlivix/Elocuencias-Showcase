package org.dpg.flow_elocuencias_app.podcast.data

import android.util.Log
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
                val allFetched = mutableListOf<Podcast>()
                var page = 1
                var hasMore = true

                while (hasMore && allFetched.size < MAX_PODCASTS) {
                    val fetched =
                        remoteDataSource.fetchAllPodcasts(page = page, perPage = PAGE_SIZE)
                    if (fetched.isEmpty()) {
                        hasMore = false
                    } else {
                        allFetched.addAll(fetched)
                        page++
                    }
                }
                // Filtra solo los podcasts que no estén ya en local
                val newPodcasts =
                    allFetched.filter { fetched -> local.none { it.id == fetched.id } }

                if (newPodcasts.isNotEmpty()) {
                    cachedPodcasts = (newPodcasts + local).take(MAX_PODCASTS)
                    localDataSource.saveAll(newPodcasts)
                    cacheInfoDataSource.insertCacheInfo(CacheInfo("podcast_list", now))
                    Log.d("PodcastRepository", "Saved ${newPodcasts.size} new podcasts to local DB")
                }

            } catch (e: Exception) {
                Log.e("PodcastRepository", "Error fetching podcasts from remote", e)
            }
        } else {
            Log.d("PodcastRepository", "Cache is still valid, using local podcasts")
        }
        return cachedPodcasts
    }

    override suspend fun getRecentPodcasts(limit: Int): List<Podcast> {
        val all = getAllPodcasts()
        return all.sortedByDescending { it.date }.take(limit)
    }

    override suspend fun getPodcastById(id: Int): Podcast {
        cachedPodcasts.firstOrNull { it.id == id }?.let { return it }
        localDataSource.getPodcastById(id)?.let { return it }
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
}
