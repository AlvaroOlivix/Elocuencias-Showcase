package org.dpg.flow_elocuencias_app.podcast.domain

import org.koin.core.annotation.Single

@Single
class GetLatestPodcastUseCase(private val podcastRepository: PodcastRepository) {
    suspend operator fun invoke(limit: Int = 30): List<Podcast> {
        return podcastRepository.getRecentPodcasts(limit)
    }
}