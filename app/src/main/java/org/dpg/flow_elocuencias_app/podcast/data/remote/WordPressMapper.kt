package org.dpg.flow_elocuencias_app.podcast.data.remote

import org.dpg.flow_elocuencias_app.podcast.domain.Podcast
import org.dpg.flow_elocuencias_app.podcast.domain.Rendered

fun WpPodcast.toPodcast(): Podcast {
    val imageUrl = embedded?.wpFeaturedmedia?.firstOrNull()?.sourceUrl
    val authorName = embedded?.author?.firstOrNull()?.name
    val audioUrl = if (acf != null && acf.isJsonObject) {
        acf.asJsonObject.get("audio")?.asString
    } else null

    return Podcast(
        id = id,
        title = title.rendered,
        description = content.rendered,
        excerpt = excerpt?.rendered,
        audioUrl = audioUrl,
        imageUrl = imageUrl,
        authorName = authorName,
        publishDate = date,
        modifiedDate = modified,
        embedded = embedded
    )
}
fun Podcast.toWpPodcast(): WpPodcast {
    return WpPodcast(
        id = id,
        title = Rendered(title),
        content = Rendered(description),
        excerpt = Rendered(excerpt ?: ""),
        date = publishDate,
        modified = modifiedDate,
        featuredMedia = null,
        author = 0,
        embedded = embedded,
        acf = null
    )
}

