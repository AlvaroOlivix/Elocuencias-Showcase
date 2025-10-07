package org.dpg.flow_elocuencias_app.podcast.data.local

import com.google.gson.Gson
import org.dpg.flow_elocuencias_app.podcast.domain.Podcast

fun Podcast.toEntity(lastUpdated: Long, pageNumber: Int) = PodcastEntity(
    id = id,
    title = title,
    content = content,
    date = date,
    authorName = authorName,
    audioUrl = audioUrl,
    imageUrl = imageUrl,
    propietarios = Gson().toJson(propietarios),
    lastUpdated = lastUpdated,
    pageNumber = pageNumber
)

fun PodcastEntity.toDomain() = Podcast(
    id = id,
    title = title,
    content = content,
    date = date,
    authorName = authorName,
    audioUrl = audioUrl,
    imageUrl = imageUrl,
    propietarios = Gson().fromJson(propietarios, Array<Int>::class.java).toList()
)
