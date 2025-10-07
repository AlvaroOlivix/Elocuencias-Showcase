package org.dpg.flow_elocuencias_app.podcast.domain

import org.koin.core.annotation.Single

@Single
class GetPodcastListUseCase(private val repository: PodcastRepository) {
    suspend operator fun invoke(page: Int): List<Podcast> {
        return repository.getPodcastsByPage(page)
    }
}
