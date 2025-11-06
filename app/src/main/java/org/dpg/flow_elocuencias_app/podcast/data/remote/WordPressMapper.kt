package org.dpg.flow_elocuencias_app.podcast.data.remote

import com.google.gson.JsonArray
import com.google.gson.JsonPrimitive
import org.dpg.flow_elocuencias_app.core.extension.extractAudioUrlJsoup
import org.dpg.flow_elocuencias_app.feature.category.domain.Category
import org.dpg.flow_elocuencias_app.podcast.domain.Podcast

fun WpPodcast.toPodcast(): Podcast {
    val mainAuthor = embedded?.author?.firstOrNull()?.name ?: "Desconocido"
    val rawAudio = acf?.audio ?: acf?.mediaId
    val audioUrl = rawAudio?.extractAudioUrlJsoup() ?: rawAudio
    val imageUrl = embedded?.wpFeaturedmedia?.firstOrNull()?.sourceUrl ?: ""
    val description = content.rendered.replace(Regex("<[^>]*>"), "").trim()
    val owner: List<Int> = when {
        acf?.owner?.isJsonArray == true ->
            acf.owner.asJsonArray.mapNotNull { it.asInt }

        acf?.owner?.isJsonPrimitive == true && acf.owner.asJsonPrimitive.isNumber ->
            listOf(acf.owner.asInt)

        else -> emptyList()
    }
    val categories: List<Category> = embedded?.wpTerm
        ?.flatten()
        ?.map { Category(it.id, it.name, it.count) }
        ?: emptyList()
    val mediaUrl = acf?.videoUrl



    return Podcast(
        id = id,
        title = title.rendered,
        content = description,
        audioUrl = audioUrl,
        imageUrl = imageUrl,
        authorName = mainAuthor,
        date = date,
        owner = owner,
        categories = categories,
        mediaUrl = mediaUrl,
        channelIdList = acf?.channelIdList ?: emptyList()
    )
}

