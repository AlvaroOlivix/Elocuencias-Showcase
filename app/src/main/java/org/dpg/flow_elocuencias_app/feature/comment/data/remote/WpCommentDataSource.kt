package org.dpg.flow_elocuencias_app.feature.comment.data.remote

import org.dpg.flow_elocuencias_app.feature.comment.domain.Comment
import org.koin.core.annotation.Single

@Single
class WpCommentDataSource(val repliesAPi: WpCommentApi) {

    suspend fun getComments(podcastId: Int): List<Comment> {
        return repliesAPi.getComments(podcastId).map {
            it.toDomain()
        }
    }
}