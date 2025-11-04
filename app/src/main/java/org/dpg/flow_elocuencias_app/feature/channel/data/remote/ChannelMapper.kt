package org.dpg.flow_elocuencias_app.feature.channel.data.remote

import org.dpg.flow_elocuencias_app.feature.channel.domain.Channel

fun WpChannel.toDomain(): Channel {
    return Channel(
        id = id,
        title = title.rendered,
        podcastsIds = emptyList(),
        link = link,
        logoId = acf?.logotypeChannelId
    )
}
