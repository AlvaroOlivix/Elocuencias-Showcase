package org.dpg.flow_elocuencias_app.podcast.data.remote

import org.dpg.flow_elocuencias_app.feature.channel.data.remote.WpMedia
import org.koin.core.annotation.Single
import retrofit2.Response


@Single
class PodcastDataSource(private val podcastApi: WordPressApi) {

    suspend fun fetchAllPodcasts(page: Int = 1, perPage: Int = 100): Response<List<WpPodcast>> {
        return podcastApi.getAllPodcasts(page = page, perPage = perPage)
    }

    suspend fun fetchLatestPodcasts(limit: Int = 30): Response<List<WpPodcast>> {
        return podcastApi.getLatestPodcasts(limit)
    }
    suspend fun fetchMedia(mediaId: Int): Response<WpMedia> {
        return podcastApi.getMedia(mediaId)
    }
}