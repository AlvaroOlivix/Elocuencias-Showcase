package org.dpg.flow_elocuencias_app.podcast.domain

interface PodcastRepository {
    suspend fun getPodcastsByPage(page: Int): List<Podcast>
    suspend fun getPodcastById(id: Int): Podcast
}