package org.dpg.flow_elocuencias_app.feature.channel.data.local.room

import org.dpg.flow_elocuencias_app.feature.channel.domain.Channel
import org.koin.core.annotation.Single

@Single
class DbChannelLocalDataSource(val dao: ChannelDao) {
    suspend fun getChannels(): List<Channel> {
        return dao.getAllChannels().map { it.toDomain() }
    }

    suspend fun searchChannels(query: String): List<Channel> {
        return dao.searchChannels(query).map { it.toDomain() }
    }

    suspend fun getChannelById(id: Int): Channel {
        return dao.getChannelById(id).toDomain()
    }

    suspend fun saveAll(channels: List<Channel>) {
        dao.insertChannels(*channels.map { it.toEntity() }.toTypedArray())
    }
}