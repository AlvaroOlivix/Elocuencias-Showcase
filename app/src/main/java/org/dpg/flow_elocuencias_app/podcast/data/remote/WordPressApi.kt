package org.dpg.flow_elocuencias_app.podcast.data.remote

import org.dpg.flow_elocuencias_app.feature.channel.data.remote.WpMedia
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
    @GET("wp-json/wp/v2/media/{id}")
    suspend fun getMedia(
        @Path("id") mediaId: Int
    ): Response<WpMedia>
}