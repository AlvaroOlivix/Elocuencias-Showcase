package org.dpg.flow_elocuencias_app.channel.data.remote

import org.dpg.flow_elocuencias_app.channel.domain.Channel
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ChannelRemoteDataSource {
    private val retrofit = Retrofit.Builder()
        .baseUrl("https://elocuencias.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val api: WordPressApiChannel = retrofit.create(WordPressApiChannel::class.java)

    suspend fun fetchChannels(page: Int = 1, perPage: Int = 10): List<Channel>{
        return api.getChannels(perPage, page)
    }
}