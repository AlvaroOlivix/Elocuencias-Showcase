package org.dpg.flow_elocuencias_app.feature.channel.domain

interface ChannelRepository {
    suspend fun getChannels(onPageLoaded: (List<Channel>) -> Unit): List<Channel>
    suspend fun getChannelById(id: Int): Channel
    suspend fun searchChannels(query: String): List<Channel>
    suspend fun loadNextPage(currentSize: Int): List<Channel>

}