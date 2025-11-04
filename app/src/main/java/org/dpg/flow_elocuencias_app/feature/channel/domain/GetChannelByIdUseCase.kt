package org.dpg.flow_elocuencias_app.feature.channel.domain

class GetChannelByIdUseCase(val repository: ChannelRepository) {
    suspend operator fun invoke(channelId: Int): Channel? {
        return repository.getChannelById(channelId)
    }
}