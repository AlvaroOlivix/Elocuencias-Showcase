package org.dpg.flow_elocuencias_app.podcast.domain

interface PodcastRepository {
    suspend fun getPodcasts(page: Int): Pair<List<Podcast>,Int>
    suspend fun getPodcastById(id: Int): Podcast
}