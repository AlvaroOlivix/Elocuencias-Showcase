package org.dpg.flow_elocuencias_app.feature.comment.data

import org.dpg.flow_elocuencias_app.feature.comment.data.remote.NewComment
import org.dpg.flow_elocuencias_app.feature.comment.data.remote.WpCommentDataSource
import org.dpg.flow_elocuencias_app.feature.comment.domain.Comment
import org.dpg.flow_elocuencias_app.feature.comment.domain.CommentRepository
import org.koin.core.annotation.Single

@Single
class CommentDataRepository(
    val remoteDataSource: WpCommentDataSource) : CommentRepository {
    override suspend fun getComments(podcastId: Int): List<Comment> {
        return try {
            remoteDataSource.getComments(podcastId)
        } catch (e: Exception) {
            emptyList()
        }
    }

    override suspend fun addComment(newComment: NewComment): Comment {
        return remoteDataSource.createComment(newComment)
    }
}