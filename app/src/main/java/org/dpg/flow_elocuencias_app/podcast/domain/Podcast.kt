package org.dpg.flow_elocuencias_app.podcast.domain

import org.dpg.flow_elocuencias_app.podcast.data.remote.Embedded

data class Podcast(
    val id: Int,
    val title: String,
    val description: String,
    val excerpt: String?,
    val audioUrl: String?,
    val imageUrl: String?,
    val authorName: String?,
    val publishDate: String,
    val modifiedDate: String,
    val embedded: Embedded?

)

data class Rendered(val rendered: String)
