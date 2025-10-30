package org.dpg.flow_elocuencias_app.feature.comment.data.remote

import org.dpg.flow_elocuencias_app.feature.comment.domain.Comment
import org.dpg.flow_elocuencias_app.feature.user.data.UserLocalManage
import org.koin.core.annotation.Single

@Single
class WpCommentDataSource(
    val repliesAPi: WpCommentApi,
    val userLocalManage: UserLocalManage
) {

    suspend fun getComments(podcastId: Int): List<Comment> {
        return repliesAPi.getComments(podcastId).map {
            it.toDomain()
        }
    }

    suspend fun createComment(newComment: NewComment): Comment {
        val token = userLocalManage.getToken()
            ?: throw IllegalStateException("User is not logged in or token is missing")
        return repliesAPi.createComment(
            token = "Bearer $token",
            newComment = newComment
        ).toDomain()
    }
}