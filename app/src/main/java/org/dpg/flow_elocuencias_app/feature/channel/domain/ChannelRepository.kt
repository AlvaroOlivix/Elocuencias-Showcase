package org.dpg.flow_elocuencias_app.feature.channel.domain

interface ChannelRepository {
    suspend fun getChannels(page: Int): List<Channel>
    suspend fun getChannelById(id: Int): Channel
}