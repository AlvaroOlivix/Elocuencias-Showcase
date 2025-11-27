package org.dpg.flow_elocuencias_app.feature.channel.domain

data class Channel(
    val id: Int,
    val title: String,
    val logoUrl: String?,
    val backgroundUrl: String?,
    val description: String,
    val podcastsIds: List<Int>,
    val link: String,
    val date: String,
)