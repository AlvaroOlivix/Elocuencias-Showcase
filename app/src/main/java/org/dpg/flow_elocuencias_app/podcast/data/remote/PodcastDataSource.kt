package org.dpg.flow_elocuencias_app.podcast.data.remote

import org.dpg.flow_elocuencias_app.podcast.domain.Podcast
import org.dpg.flow_elocuencias_app.feature.channel.data.remote.WpMedia
import org.koin.core.annotation.Single
import retrofit2.Response


@Single
class PodcastDataSource(private val podcastApi: WordPressApi) {

    suspend fun fetchAllPodcasts(page: Int = 1, perPage: Int = 100): List<Podcast> {
        val response = podcastApi.getAllPodcasts(page = page, perPage = perPage)
        if (response.isSuccessful) {
            return response.body()?.map { it.toPodcast() } ?: emptyList()
        } else {
            throw Exception("Error fetching podcasts: ${response.code()} - ${response.message()}")
        }
    }
    suspend fun fetchMedia(mediaId: Int): Response<WpMedia> {
        return podcastApi.getMedia(mediaId)
    }
}