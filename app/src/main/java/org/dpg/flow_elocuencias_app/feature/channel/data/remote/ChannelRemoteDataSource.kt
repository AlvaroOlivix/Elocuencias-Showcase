package org.dpg.flow_elocuencias_app.feature.channel.data.remote

import org.dpg.flow_elocuencias_app.feature.channel.domain.Channel
import org.koin.core.annotation.Single

@Single
class ChannelRemoteDataSource(val api: WordPressApiChannel) {
    suspend fun fetchChannels(page: Int = 1, perPage: Int = 100): List<Channel> {
        return api.getChannels(perPage, page).map {
            it.toDomain()
        }
    }

    suspend fun fetchChannel(id: Int): Channel {
        return api.getChannelById(id).toDomain()
    }
}