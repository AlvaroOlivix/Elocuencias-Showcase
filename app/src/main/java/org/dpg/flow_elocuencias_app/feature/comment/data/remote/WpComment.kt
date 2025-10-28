package org.dpg.flow_elocuencias_app.feature.comment.data.remote

import com.google.gson.annotations.SerializedName

data class WpComment(
    val id: Int,
    val podcastId: Int,
    @SerializedName("author_name")
    val authorName: String,
    val content: Rendered,
    val date: String
)

data class Rendered(val rendered: String)
