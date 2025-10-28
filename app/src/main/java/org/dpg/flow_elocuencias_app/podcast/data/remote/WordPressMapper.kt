package org.dpg.flow_elocuencias_app.podcast.data.remote

import org.dpg.flow_elocuencias_app.core.extension.extractAudioUrlJsoup
import org.dpg.flow_elocuencias_app.feature.category.domain.Category
import org.dpg.flow_elocuencias_app.podcast.domain.Podcast

fun WpPodcast.toPodcast(): Podcast {
    // Autor principal: solo del campo oficial _embedded.author
    val mainAuthor = embedded?.author?.firstOrNull()?.name ?: "Desconocido"


    val rawAudio = acf?.audio ?: acf?.mediaId
    val audioUrl = rawAudio?.extractAudioUrlJsoup() ?: rawAudio
    val imageUrl = embedded?.wpFeaturedmedia?.firstOrNull()?.sourceUrl ?: ""
    val description = content.rendered.replace(Regex("<[^>]*>"), "").trim()
    val propietarios: List<Int> = when {
        acf?.propietario?.isJsonArray == true ->
            acf.propietario.asJsonArray.mapNotNull { it.asInt }

        acf?.propietario?.isJsonPrimitive == true && acf.propietario.asJsonPrimitive.isNumber ->
            listOf(acf.propietario.asInt)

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
        propietarios = propietarios,
        categories = categories,
        mediaUrl = mediaUrl
    )
}

