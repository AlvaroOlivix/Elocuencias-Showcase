package org.dpg.flow_elocuencias_app.podcast.data

import android.util.Log
import org.dpg.flow_elocuencias_app.podcast.data.local.DbPodcastDataSource
import org.dpg.flow_elocuencias_app.podcast.data.local.cache.CacheInfo
import org.dpg.flow_elocuencias_app.podcast.data.local.cache.CacheInfoDataSource
import org.dpg.flow_elocuencias_app.podcast.data.remote.PodcastDataSource
import org.dpg.flow_elocuencias_app.podcast.domain.Podcast
import org.dpg.flow_elocuencias_app.podcast.domain.PodcastRepository
import org.koin.core.annotation.Single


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
                val fetched = remoteDataSource.fetchAllPodcasts()
                Log.d("PodcastRepository", "Fetched ${fetched.size} podcasts from remote")

                val newPodcasts = fetched.filter { fetchedPodcast ->
                    local.none { it.id == fetchedPodcast.id }
                }
                if (newPodcasts.isNotEmpty()) {
                    cachedPodcasts = (newPodcasts + local).take(200)
                    localDataSource.saveAll(newPodcasts)
                    cacheInfoDataSource.insertCacheInfo(CacheInfo("podcast_list", now))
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
        Log.d("PodcastRepository", "Fetching $limit recent podcasts")
        val all = getAllPodcasts()
        val recent = all.sortedByDescending { it.date }.take(limit)
        Log.d("PodcastRepository", "Returning ${recent.size} recent podcasts")
        return recent
    }

    override suspend fun getPodcastById(id: Int): Podcast {
        cachedPodcasts.firstOrNull { it.id == id }?.let {
            return it
        }
        localDataSource.getPodcastById(id)?.let {
            return it
        }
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
}
