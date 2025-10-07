package org.dpg.flow_elocuencias_app.podcast.domain


data class Podcast(
    val id: Int,
    val title: String,
    val content: String,
    val date: String,
    val authorName: String?,
    val audioUrl: String?,
    val imageUrl: String?,
    val propietarios: List<Int>
)


