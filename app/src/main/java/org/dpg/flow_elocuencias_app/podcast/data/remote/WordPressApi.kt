package org.dpg.flow_elocuencias_app.podcast.data.remote

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query


interface WordPressApi {
    @GET("wp-json/wp/v2/podcast")
    suspend fun getPodcasts(
        @Query("page") page: Int,
        @Query("per_page") perPage: Int,
        @Query("_embed") embed: Boolean = true
    ): Response<List<WpPodcast>>


    @GET("wp-json/wp/v2/podcast/{id}?_embed")
    suspend fun getPodcastById(@Path("id") id: Int): Response<WpPodcast>


}