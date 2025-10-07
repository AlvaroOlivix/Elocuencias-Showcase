package org.dpg.flow_elocuencias_app.podcast.data.remote

import org.dpg.flow_elocuencias_app.podcast.domain.Podcast
import org.koin.core.annotation.Single


@Single
class PodcastDataSource(private val podcastApi: WordPressApi) {
    suspend fun fetchPodcasts(page: Int, pageSize: Int): List<Podcast> {
        val response = podcastApi.getPodcasts(page, pageSize)
        val podcasts = response.body()?.map { it.toPodcast() } ?: emptyList()
        return podcasts
    }

    suspend fun fetchPodcastById(id: Int): Podcast {
        val response = podcastApi.getPodcastById(id)
        return response.body()?.toPodcast()
            ?: throw Exception("Podcast not found")
    }
}

