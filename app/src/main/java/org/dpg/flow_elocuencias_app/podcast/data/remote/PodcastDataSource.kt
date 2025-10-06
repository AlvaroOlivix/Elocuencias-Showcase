package org.dpg.flow_elocuencias_app.podcast.data.remote

import org.dpg.flow_elocuencias_app.podcast.domain.Podcast
import org.koin.core.annotation.Single


@Single
class PodcastDataSource(private val podcastApi: WordPressApi) {
    suspend fun fetchPodcasts(page: Int = 1, perPage: Int = 15): Pair<List<Podcast>, Int> {
        val response = podcastApi.getPodcasts(perPage, page, order = "desc")
        val podcasts = response.body()?.map { it.toPodcast() } ?: emptyList()
        val totalPages = response.headers()["X-WP-TotalPages"]?.toIntOrNull() ?: 1
        return Pair(podcasts, totalPages)
    }

    suspend fun fetchPodcastById(id: Int): Podcast {
        val response = podcastApi.getPodcastById(id)
        return response.body()?.toPodcast()
            ?: throw Exception("Podcast not found")
    }
}

