package org.dpg.flow_elocuencias_app.feature.comment.domain

data class Comment(
    val id: Int,
    val podcastId: Int,
    val authorName: String,
    val content: String,
    val date: String
)