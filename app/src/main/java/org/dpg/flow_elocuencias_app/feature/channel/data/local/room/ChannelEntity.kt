package org.dpg.flow_elocuencias_app.feature.channel.data.local.room

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

const val CHANNEL_TABLE_NAME = "channels"

@Entity(tableName = CHANNEL_TABLE_NAME)
data class ChannelEntity(
    @PrimaryKey @ColumnInfo(name = "id") val id: Int,
    @ColumnInfo(name = "title") val title: String,
    @ColumnInfo(name = "logo_url") val logoUrl: String? = null,
    @ColumnInfo(name = "background_url") val backgroundUrl: String? = null,
    @ColumnInfo(name = "description") val description: String,
    @ColumnInfo(name = "podcastsIds") val podcastsIds: List<Int> =emptyList(),
    @ColumnInfo(name = "link") val link: String,
    @ColumnInfo(name = "date") val date: String,
    )
