package org.dpg.flow_elocuencias_app.feature.channel.data.local.room

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.dpg.flow_elocuencias_app.feature.channel.domain.Channel
import org.koin.core.annotation.Single

@Single
class DbChannelLocalDataSource(val dao: ChannelDao) {
    fun getChannels(): Flow<List<Channel>> =
        dao.getAllChannels().map { list -> list.map { it.toDomain() } }
    fun searchChannels(query: String): Flow<List<Channel>> =
        dao.searchChannels(query).map { list -> list.map { it.toDomain() } }
    suspend fun getChannelById(id: Int): Channel =
        dao.getChannelById(id).toDomain()
    suspend fun saveAll(channels: List<Channel>) {
        dao.insertChannels(*channels.map { it.toEntity() }.toTypedArray())
    }
}