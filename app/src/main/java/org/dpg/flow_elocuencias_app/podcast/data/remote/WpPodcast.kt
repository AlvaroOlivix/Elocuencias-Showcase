package org.dpg.flow_elocuencias_app.podcast.data.remote

import com.google.gson.JsonElement
import com.google.gson.annotations.SerializedName
import org.dpg.flow_elocuencias_app.podcast.domain.Rendered

data class WpPodcast(
    val id: Int,
    val title: Rendered,
    val content: Rendered,
    val excerpt: Rendered?,
    val date: String,
    val modified: String,
    @SerializedName("featured_media") val featuredMedia: Int?,
    val author: Int,
    @SerializedName("_embedded") val embedded: Embedded?,
    @SerializedName("acf") val acf: JsonElement?
)

data class Embedded(
    val author: List<Author>?,
    @SerializedName("wp:featuredmedia") val wpFeaturedmedia: List<FeaturedMedia>?
)
data class Author(val name: String)
data class FeaturedMedia(@SerializedName("source_url") val sourceUrl: String)