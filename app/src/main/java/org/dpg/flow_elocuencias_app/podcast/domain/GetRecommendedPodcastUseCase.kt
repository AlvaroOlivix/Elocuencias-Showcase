package org.dpg.flow_elocuencias_app.podcast.domain

import org.koin.core.annotation.Single

@Single
class GetRecommendedPodcastUseCase(private val repository: PodcastRepository) {
    suspend operator fun invoke(): List<Podcast> {
        return repository.getRecommendedPodcasts()
    }
}
