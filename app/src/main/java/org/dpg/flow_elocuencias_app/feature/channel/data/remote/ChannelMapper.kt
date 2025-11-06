package org.dpg.flow_elocuencias_app.feature.channel.data.remote

import org.dpg.flow_elocuencias_app.feature.channel.domain.Channel

fun WpChannel.toDomain(): Channel {
    val logoUrl = embedded?.featuredMedia?.firstOrNull()?.sourceUrl.orEmpty()

    return Channel(
        id = id,
        title = title.rendered,
        description = content.rendered,
        logoUrl = logoUrl,
        backgroundUrl = logoUrl,
        podcastsIds = emptyList(),
        link = link
    )
}
