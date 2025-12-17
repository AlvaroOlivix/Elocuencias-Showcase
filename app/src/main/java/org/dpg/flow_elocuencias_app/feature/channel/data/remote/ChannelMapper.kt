package org.dpg.flow_elocuencias_app.feature.channel.data.remote

import org.dpg.flow_elocuencias_app.feature.channel.domain.Channel

fun WpChannel.toDomain(
    logoUrl: String? = null,
    backgroundUrl: String? = null
): Channel {
    return Channel(
        id = this.id,
        title = this.title.rendered,
        description = this.content.rendered,
        link = this.link,
        logoUrl = logoUrl,
        backgroundUrl = backgroundUrl,
        podcastsIds = emptyList(),
        date = modified
    )
}
