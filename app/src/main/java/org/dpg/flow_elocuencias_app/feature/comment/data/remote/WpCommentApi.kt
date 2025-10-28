package org.dpg.flow_elocuencias_app.feature.comment.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface WpCommentApi {

    @GET("wp-json/wp/v2/comments")
    suspend fun getComments(
        @Query("post") postId: Int
    ): List<WpComment>
}
