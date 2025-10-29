package org.dpg.flow_elocuencias_app.feature.comment.domain

import org.dpg.flow_elocuencias_app.feature.comment.data.remote.NewComment

interface CommentRepository {
    suspend fun getComments(podcastId: Int): List<Comment>
    suspend fun addComment(newComment: NewComment): Comment
}