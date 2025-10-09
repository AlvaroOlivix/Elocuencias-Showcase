package org.dpg.flow_elocuencias_app.channel.domain

interface ChannelRepository {
    suspend fun getChannels(page: Int): List<Channel>
}