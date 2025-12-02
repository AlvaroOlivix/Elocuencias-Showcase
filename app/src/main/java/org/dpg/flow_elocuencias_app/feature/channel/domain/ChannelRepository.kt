package org.dpg.flow_elocuencias_app.feature.channel.domain

import kotlinx.coroutines.flow.Flow

interface ChannelRepository {
    fun getChannels(): Flow<List<Channel>>
    suspend fun getChannelById(id: Int): Channel
    fun searchChannels(query: String): Flow<List<Channel>>
    suspend fun loadNextPage(currentSize: Int): List<Channel>

}