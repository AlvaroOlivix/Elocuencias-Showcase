package org.dpg.flow_elocuencias_app.podcast.data.remote
import org.dpg.flow_elocuencias_app.podcast.domain.Podcast

suspend fun WpPodcast.toPodcast(): Podcast {
    // Autor principal: solo del campo oficial _embedded.author
    val mainAuthor = embedded?.author?.firstOrNull()?.name ?: "Desconocido"

    // Audio limpio: extraer solo la URL del audio del acf
    val rawAudio = acf?.asJsonObject?.get("audio")?.asString
        ?: acf?.asJsonObject?.get("media_id")?.asString
        ?: ""
    val audioUrl = Regex("""https?://[^\s"']+\.mp3""").find(rawAudio)?.value ?: rawAudio

    // Imagen
    val imageUrl = embedded?.wpFeaturedmedia?.firstOrNull()?.sourceUrl ?: ""

    // Descripción limpia: quitar etiquetas HTML
    val description = content.rendered.replace(Regex("<[^>]*>"), "").trim()

    return Podcast(
        id = id,
        title = title.rendered,
        description = description,
        excerpt = excerpt?.rendered?.replace(Regex("<[^>]*>"), "")?.trim(),
        audioUrl = audioUrl,
        imageUrl = imageUrl,
        authorName = mainAuthor,
        coAuthors = emptyList(),
        publishDate = date,
        modifiedDate = modified,
        embedded = embedded
    )
}

