package org.dpg.flow_elocuencias_app.podcast.data.remote

import org.dpg.flow_elocuencias_app.podcast.domain.Podcast
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object PodcastDataSource {
    private val retrofit = Retrofit.Builder()
        .baseUrl("https://elocuencias.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val api: WordPressApi = retrofit.create(WordPressApi::class.java)

    suspend fun fetchPodcasts(page: Int = 1, perPage: Int = 15): Pair<List<Podcast>, Int> {
        val response = api.getPodcasts(perPage, page)
        val podcasts = response.body()?.map { it.toPodcast() } ?: emptyList()
        val totalPages = response.headers()["X-WP-TotalPages"]?.toIntOrNull() ?: 1
        return Pair(podcasts, totalPages)
    }
}

