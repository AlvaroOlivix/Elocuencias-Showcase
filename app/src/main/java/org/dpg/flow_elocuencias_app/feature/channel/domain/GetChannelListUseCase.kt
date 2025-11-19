package org.dpg.flow_elocuencias_app.feature.channel.domain

import org.koin.core.annotation.Single


@Single
class GetChannelListUseCase(private val channelRepository: ChannelRepository) {
    suspend operator fun invoke(onPageLoaded: (List<Channel>) -> Unit): List<Channel> {
        return channelRepository.getChannels(onPageLoaded)
    }

}