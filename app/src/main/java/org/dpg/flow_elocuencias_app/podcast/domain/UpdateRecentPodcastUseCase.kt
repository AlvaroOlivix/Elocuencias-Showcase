package org.dpg.flow_elocuencias_app.podcast.domain

import org.koin.core.annotation.Single

@Single
class UpdateRecentPodcastUseCase(private val repo: PodcastRepository) {
    suspend operator fun invoke(limit: Int = 30) =
        repo.updateRecentPodcasts(limit)
}
