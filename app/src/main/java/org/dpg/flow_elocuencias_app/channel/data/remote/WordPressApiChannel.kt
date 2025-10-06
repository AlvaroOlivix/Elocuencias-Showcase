package org.dpg.flow_elocuencias_app.channel.data.remote

import org.dpg.flow_elocuencias_app.channel.domain.Channel
import retrofit2.http.GET
import retrofit2.http.Query


interface WordPressApiChannel {

    @GET("wp-json/wp/v2/canal")
    suspend fun getChannels(
        @Query("per_page") perPage: Int,
        @Query("page") page: Int
    ): List<Channel>
}