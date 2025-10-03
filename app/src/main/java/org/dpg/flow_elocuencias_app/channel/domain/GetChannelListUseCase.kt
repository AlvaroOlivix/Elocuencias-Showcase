package org.dpg.flow_elocuencias_app.channel.domain

class GetChannelListUseCase(private val channelRepository: ChannelRepository) {
    suspend operator fun invoke(page: Int): List<Channel>{
        return channelRepository.getChannels(page)
    }

}