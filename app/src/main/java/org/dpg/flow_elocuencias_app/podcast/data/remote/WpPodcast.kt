package org.dpg.flow_elocuencias_app.podcast.data.remote

import com.google.gson.JsonElement
import com.google.gson.annotations.SerializedName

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
data class Author(
    val id: Int,
    val name: String,
    val url: String? = null,
    val description: String? = null,
    val link: String? = null,
    val slug: String? = null,
    val acf: Map<String, Any>? = null
)

data class FeaturedMedia(@SerializedName("source_url") val sourceUrl: String)

data class Rendered(val rendered: String)
