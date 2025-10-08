package org.dpg.flow_elocuencias_app.podcast.domain

import org.koin.core.annotation.Single

@Single
class GetPodcastListUseCase(private val repository: PodcastRepository) {
    suspend operator fun invoke(): List<Podcast> {
        return repository.getAllPodcasts()
    }
}
