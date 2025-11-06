package org.dpg.flow_elocuencias_app.podcast.domain

import org.koin.core.annotation.Single

@Single
class GetPodcastByChannelId(private val repository: PodcastRepository) {
    suspend operator fun invoke(channelId: Int): List<Podcast> {
        return repository.getPodcastByChannel(channelId)
    }
}
