package org.dpg.flow_elocuencias_app.feature.channel.domain

data class Channel(
    val id: Int,
    val title: String,
    val logoId: Int?,
    val podcastsIds: List<Int>,
    val link: String
)