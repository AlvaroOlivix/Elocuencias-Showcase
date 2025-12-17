package org.dpg.flow_elocuencias_app.feature.channel.data.local.room

import org.dpg.flow_elocuencias_app.feature.channel.domain.Channel

fun Channel.toEntity(): ChannelEntity {
    return ChannelEntity(
        id = this.id,
        title = this.title,
        description = this.description,
        link = this.link,
        backgroundUrl = this.backgroundUrl,
        logoUrl = this.logoUrl,
        podcastsIds = podcastsIds,
        date = date
    )
}

fun ChannelEntity.toDomain(): Channel {
    return Channel(
        id = this.id,
        title = this.title,
        description = this.description,
        link = this.link,
        backgroundUrl = this.backgroundUrl,
        logoUrl = this.logoUrl,
        podcastsIds = podcastsIds,
        date = date
    )
}