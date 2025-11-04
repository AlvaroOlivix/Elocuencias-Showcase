package org.dpg.flow_elocuencias_app.feature.channel.domain

import org.koin.core.annotation.Single


@Single
class GetChannelListUseCase(private val channelRepository: ChannelRepository) {
    suspend operator fun invoke(page: Int): List<Channel>{
        return channelRepository.getChannels(page)
    }

}