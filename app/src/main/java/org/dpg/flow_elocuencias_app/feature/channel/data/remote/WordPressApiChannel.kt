package org.dpg.flow_elocuencias_app.feature.channel.data.remote

import org.dpg.flow_elocuencias_app.feature.channel.domain.Channel
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query


interface WordPressApiChannel {

    @GET("wp-json/wp/v2/canal")
    suspend fun getChannels(
        @Query("per_page") perPage: Int,
        @Query("page") page: Int
    ): List<WpChannel>
    @GET("wp/v2/canal/{id}")
    suspend fun getChannelById(
        @Path("id") id: Int,
        @Query("_embed") embed: Boolean = true
    ): WpChannel
}