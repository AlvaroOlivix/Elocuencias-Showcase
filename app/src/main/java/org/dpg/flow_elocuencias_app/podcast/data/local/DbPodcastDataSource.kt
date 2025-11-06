package org.dpg.flow_elocuencias_app.podcast.data.local


import org.dpg.flow_elocuencias_app.podcast.domain.Podcast
import org.koin.core.annotation.Single

@Single
class DbPodcastDataSource(private val podcastDao: PodcastDao) {
    suspend fun getAll(): List<Podcast> {
        return podcastDao.getAllPodcasts().map { it.toDomain() }
    }

    suspend fun saveAll(podcasts: List<Podcast>) {
        podcastDao.insertAll(*podcasts.map { it.toEntity() }.toTypedArray())
    }

    suspend fun getPodcastById(id: Int): Podcast? {
        return podcastDao.getPodcastById(id)?.toDomain()
    }

    suspend fun getRecommendedPodcasts(): List<Podcast> {
        return podcastDao.getRecommendedPodcasts().map { it.toDomain() }
    }

    suspend fun markAsRecommended(ids: List<Int>) {
        podcastDao.markAsRecommended(ids)
    }

    suspend fun searchPodcasts(query: String): List<Podcast> {
        return podcastDao.searchPodcasts(query).map { it.toDomain() }
    }

    suspend fun getPodcastByChannel(channelId: Int): List<Podcast> {
        return podcastDao.getPodcastByChannelId(channelId).map { it.toDomain() }
    }
}