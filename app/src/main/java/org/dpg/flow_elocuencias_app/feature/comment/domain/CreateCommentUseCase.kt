package org.dpg.flow_elocuencias_app.feature.comment.domain

import org.dpg.flow_elocuencias_app.feature.comment.data.remote.NewComment
import org.koin.core.annotation.Single

@Single
class CreateCommentUseCase(val repository: CommentRepository) {
    suspend operator fun invoke(newComment: NewComment): Comment {
       return repository.addComment(newComment)
    }

}