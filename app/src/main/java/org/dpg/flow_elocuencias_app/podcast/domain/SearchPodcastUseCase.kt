package org.dpg.flow_elocuencias_app.podcast.domain

import org.koin.core.annotation.Single

@Single
class SearchPodcastUseCase(val repository: PodcastRepository) {
    suspend operator fun invoke(query: String): List<Podcast> {
        return repository.searchPodcasts(query)
    }
}