package org.dpg.flow_elocuencias_app.channel.data.remote

import org.dpg.flow_elocuencias_app.channel.domain.Channel
import org.koin.core.annotation.Single

@Single
class ChannelRemoteDataSource(val api: WordPressApiChannel) {

    suspend fun fetchChannels(page: Int = 1, perPage: Int = 10): List<Channel> {
        return api.getChannels(perPage, page)
    }
}