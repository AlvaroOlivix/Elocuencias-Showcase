package org.dpg.flow_elocuencias_app.feature.comment.domain

interface CommentRepository {
    suspend fun getComments(podcastId: Int): List<Comment>
}