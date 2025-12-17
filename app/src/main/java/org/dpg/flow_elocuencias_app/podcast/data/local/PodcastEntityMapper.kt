package org.dpg.flow_elocuencias_app.podcast.data.local

import com.google.gson.Gson
import org.dpg.flow_elocuencias_app.podcast.domain.Podcast

fun Podcast.toEntity() = PodcastEntity(
    id = id,
    title = title,
    content = content,
    date = date,
    authorName = authorName,
    audioUrl = audioUrl,
    imageUrl = imageUrl,
    owner = Gson().toJson(owner),
    categories = categories,
    mediaUrl = mediaUrl,
    channelIdList = channelIdList,
    mp3 = mp3,
    link = link

)

fun PodcastEntity.toDomain() = Podcast(
    id = id,
    title = title,
    content = content,
    date = date,
    authorName = authorName,
    audioUrl = audioUrl,
    imageUrl = imageUrl,
    owner = Gson().fromJson(owner, Array<Int>::class.java).toList(),
    categories = categories,
    mediaUrl = mediaUrl,
    channelIdList = channelIdList,
    link = link,
    mp3 = mp3,
)
