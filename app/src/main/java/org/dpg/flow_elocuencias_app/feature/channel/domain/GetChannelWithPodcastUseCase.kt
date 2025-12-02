package org.dpg.flow_elocuencias_app.feature.channel.domain

import org.dpg.flow_elocuencias_app.podcast.domain.Podcast
import org.dpg.flow_elocuencias_app.podcast.domain.PodcastRepository
import org.koin.core.annotation.Single

@Single
class GetChannelWithPodcastUseCase(
    private val channelRepo: ChannelRepository,
    private val podcastRepo: PodcastRepository
) {
    suspend operator fun invoke(channelId: Int): Pair<Channel, List<Podcast>> {
        val channel = channelRepo.getChannelById(channelId)
        val podcasts = podcastRepo.getPodcastByChannel(channelId)
        return channel to podcasts
    }
}