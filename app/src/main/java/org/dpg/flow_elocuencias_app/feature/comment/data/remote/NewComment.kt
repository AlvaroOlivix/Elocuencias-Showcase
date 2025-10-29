package org.dpg.flow_elocuencias_app.feature.comment.data.remote

import com.google.gson.annotations.SerializedName

data class NewComment(
    @SerializedName("post")
    val podcastId: Int,
    val content: String
)