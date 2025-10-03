package org.dpg.flow_elocuencias_app.podcast.domain

class GetPodcastListUseCase(private val repository: PodcastRepository) {
    suspend operator fun invoke(page: Int = 1): Pair<List<Podcast>, Int> {
        return repository.getPodcasts(page)
    }
}
