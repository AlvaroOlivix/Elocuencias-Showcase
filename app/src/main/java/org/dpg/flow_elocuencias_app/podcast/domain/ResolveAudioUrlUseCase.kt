package org.dpg.flow_elocuencias_app.podcast.domain

import org.koin.core.annotation.Single

@Single
class ResolveAudioUrlUseCase(private val repository: PodcastRepository) {
    suspend operator fun invoke(mediaId: Int): String? {
        return repository.resolveAudioUrl(mediaId)
    }
}
