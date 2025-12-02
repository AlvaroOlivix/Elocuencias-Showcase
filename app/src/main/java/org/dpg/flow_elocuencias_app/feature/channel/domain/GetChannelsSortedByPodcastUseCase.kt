package org.dpg.flow_elocuencias_app.feature.channel.domain

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking
import org.dpg.flow_elocuencias_app.core.extension.toDateMillis
import org.dpg.flow_elocuencias_app.podcast.domain.PodcastRepository
import org.koin.core.annotation.Single

@Single
class GetChannelsSortedByPodcastUseCase(
    private val channelRepo: ChannelRepository,
    private val podcastRepo: PodcastRepository
) {
    operator fun invoke(): Flow<List<Channel>> {
        return channelRepo.getChannels().map { channels ->
            val allPodcasts = runBlocking { podcastRepo.getAllPodcasts() }
            val latestPodcastMap: Map<Int, Long> = allPodcasts
                .flatMap { podcast ->
                    podcast.channelIdList.map { channelId ->
                        channelId to podcast.date.toDateMillis()
                    }
                }
                .groupBy({ it.first }, { it.second })
                .mapValues { (_, dates) -> dates.maxOrNull() ?: 0L }

            channels.sortedByDescending { channel -> latestPodcastMap[channel.id] ?: 0L }
        }
    }

}
