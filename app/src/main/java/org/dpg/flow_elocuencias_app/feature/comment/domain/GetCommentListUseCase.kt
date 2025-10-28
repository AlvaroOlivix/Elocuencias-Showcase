package org.dpg.flow_elocuencias_app.feature.comment.domain

import org.koin.core.annotation.Single

@Single
class GetCommentListUseCase(val repository: CommentRepository) {
    suspend operator fun invoke(podcastId: Int): List<Comment> {
        return repository.getComments(podcastId)
    }
}