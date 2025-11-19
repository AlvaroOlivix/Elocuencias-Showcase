package org.dpg.flow_elocuencias_app.feature.channel.domain

import org.koin.core.annotation.Single

@Single
class GetNextPageUseCase(private val repository: ChannelRepository) {
    suspend operator fun invoke(currentSize: Int): List<Channel> {
        return repository.loadNextPage(currentSize)
    }
}