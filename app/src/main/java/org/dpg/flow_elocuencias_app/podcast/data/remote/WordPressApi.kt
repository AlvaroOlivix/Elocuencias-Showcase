package org.dpg.flow_elocuencias_app.podcast.data.remote

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query


interface WordPressApi {

    @GET("wp-json/wp/v2/podcast")
    suspend fun getAllPodcasts(
        @Query("per_page") perPage: Int = 100,
        @Query("page") page: Int = 1,
        @Query("_embed") embed: Boolean = true
    ): Response<List<WpPodcast>>

    @GET("wp-json/wp/v2/podcast")
    suspend fun getLatestPodcasts(
        @Query("per_page") limit: Int = 30,
        @Query("_embed") embed: Boolean = true
    ): Response<List<WpPodcast>>

    @GET("wp-json/wp/v2/podcast/{id}")
    suspend fun getPodcastById(
        @Path("id") id: Int,
        @Query("_embed") embed: Boolean = true
    ): Response<WpPodcast>
}