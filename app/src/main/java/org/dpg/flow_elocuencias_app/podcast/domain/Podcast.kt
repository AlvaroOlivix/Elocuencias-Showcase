package org.dpg.flow_elocuencias_app.podcast.domain

import org.dpg.flow_elocuencias_app.feature.category.domain.Category


data class Podcast(
    val id: Int,
    val title: String,
    val content: String,
    val date: String,
    val authorName: String?,
    val audioUrl: String?,
    val mp3: Int?,
    val mediaUrl: String? = null,
    val imageUrl: String?,
    val owner: List<Int> = emptyList(),
    val categories: List<Category> = emptyList(),
    val channelIdList: List<Int> = emptyList(),
    val link: String
)


