package org.dpg.flow_elocuencias_app.podcast.data.remote

import org.dpg.flow_elocuencias_app.podcast.domain.User
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query


interface WordPressApi {
    @GET("wp-json/wp/v2/podcast?_embed")
    suspend fun getPodcasts(
        @Query("per_page") perPage: Int,
        @Query("page") page: Int,
        @Query("order") order: String = "desc"
    ): Response<List<WpPodcast>>


    @GET("wp-json/wp/v2/podcast/{id}?_embed")
    suspend fun getPodcastById(@Path("id") id: Int): Response<WpPodcast>
    @GET("wp-json/wp/v2/users/{id}")
    suspend fun getUserById(@Path("id") id: Int): Response<User>


}