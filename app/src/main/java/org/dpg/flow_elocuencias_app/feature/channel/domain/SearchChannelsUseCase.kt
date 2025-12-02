package org.dpg.flow_elocuencias_app.feature.channel.domain

import kotlinx.coroutines.flow.Flow
import org.koin.core.annotation.Single


@Single
class SearchChannelsUseCase(private val repository: ChannelRepository) {
    operator fun invoke(query: String): Flow<List<Channel>> {
        return repository.searchChannels(query)
    }
}
