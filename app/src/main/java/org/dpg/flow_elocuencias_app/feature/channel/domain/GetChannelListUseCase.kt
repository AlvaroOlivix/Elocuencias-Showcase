package org.dpg.flow_elocuencias_app.feature.channel.domain

import kotlinx.coroutines.flow.Flow
import org.koin.core.annotation.Single


@Single
class GetChannelListUseCase(private val channelRepository: ChannelRepository) {
    operator fun invoke(): Flow<List<Channel>> {
        return channelRepository.getChannels()
    }

}