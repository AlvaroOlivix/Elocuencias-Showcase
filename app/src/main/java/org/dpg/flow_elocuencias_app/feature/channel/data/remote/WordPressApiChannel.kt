package org.dpg.flow_elocuencias_app.feature.channel.data.remote

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query


interface WordPressApiChannel {

    @GET("wp-json/wp/v2/canal")
    suspend fun getChannels(
        @Query("page") page: Int = 1,
        @Query("per_page") perPage: Int = 50,
    ): Response<List<WpChannel>>
    @GET("wp-json/wp/v2/media/{id}")
    suspend fun getMedia(
        @Path("id") mediaId: Int
    ): WpMedia
}