package org.dpg.flow_elocuencias_app.podcast.data.remote

import org.dpg.flow_elocuencias_app.podcast.domain.Podcast
import org.koin.core.annotation.Single


@Single
class PodcastDataSource(private val podcastApi: WordPressApi) {

    suspend fun fetchAllPodcasts(page: Int = 1, perPage: Int = 100): List<Podcast> {
        val response = podcastApi.getAllPodcasts(page = page, perPage = perPage)
        if (response.isSuccessful) {
            return response.body()?.map { it.toPodcast() } ?: emptyList()
        } else {
            throw Exception("Error al cargar podcasts: ${response.code()}")
        }
    }

    suspend fun fetchLatestPodcasts(limit: Int = 30): List<Podcast> {
        val response = podcastApi.getLatestPodcasts(limit)
        if (response.isSuccessful) {
            return response.body()?.map { it.toPodcast() } ?: emptyList()
        } else {
            throw Exception("Error al cargar podcasts recientes: ${response.code()}")
        }
    }

    suspend fun fetchPodcastById(id: Int): Podcast {
        val response = podcastApi.getPodcastById(id)
        if (response.isSuccessful) {
            return response.body()?.toPodcast() ?: throw Exception("Podcast no encontrado")
        } else {
            throw Exception("Error al cargar podcast: ${response.code()}")
        }
    }
}


