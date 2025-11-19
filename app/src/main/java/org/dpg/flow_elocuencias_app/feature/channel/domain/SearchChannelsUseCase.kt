package org.dpg.flow_elocuencias_app.feature.channel.domain

import org.koin.core.annotation.Single


@Single
class SearchChannelsUseCase(private val repository: ChannelRepository) {
    suspend operator fun invoke(query: String): List<Channel> {
        return repository.searchChannels(query)
    }
}
