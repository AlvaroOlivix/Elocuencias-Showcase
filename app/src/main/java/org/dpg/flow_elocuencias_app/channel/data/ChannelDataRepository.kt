package org.dpg.flow_elocuencias_app.channel.data

import org.dpg.flow_elocuencias_app.channel.data.remote.ChannelRemoteDataSource
import org.dpg.flow_elocuencias_app.channel.domain.Channel
import org.dpg.flow_elocuencias_app.channel.domain.ChannelRepository
import org.koin.core.annotation.Single

@Single
class ChannelDataRepository(private val remoteDataSource: ChannelRemoteDataSource) :
    ChannelRepository {
    override suspend fun getChannels(page: Int): List<Channel>{
        return remoteDataSource.fetchChannels(page)
    }
}