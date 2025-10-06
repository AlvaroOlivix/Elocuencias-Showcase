package org.dpg.flow_elocuencias_app.podcast.domain

import org.koin.core.annotation.Single


@Single
class GetPodcastByIdUseCase(val podcastRepository: PodcastRepository) {

    suspend operator fun invoke(id: Int): Podcast {

        return podcastRepository.getPodcastById(id)
    }
}