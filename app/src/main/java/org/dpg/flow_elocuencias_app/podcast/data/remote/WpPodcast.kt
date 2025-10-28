package org.dpg.flow_elocuencias_app.podcast.data.remote

import com.google.gson.JsonElement
import com.google.gson.annotations.SerializedName

data class WpPodcast(
    val id: Int,
    val title: Rendered,
    val content: Rendered,
    val date: String,
    @SerializedName("featured_media") val featuredMedia: Int?,
    val author: Int,
    @SerializedName("_embedded") val embedded: Embedded?,
    @SerializedName("acf") val acf: AcfPodcast?,
    @SerializedName("categoria")
    val category: List<Int> = emptyList()
)

data class Term(
    val id: Int,
    val name: String,
    val count: Int
)

data class Embedded(
    val author: List<Author>?,
    @SerializedName("wp:featuredmedia") val wpFeaturedmedia: List<FeaturedMedia>?,
    @SerializedName("wp:term") val wpTerm: List<List<Term>>?
)

data class Author(
    val id: Int,
    val name: String
)

data class AcfPodcast(
    val nombre: String?,
    @SerializedName("Descripcion") val descripcion: String?,
    val audio: String?,
    @SerializedName("media_id") val mediaId: String?,
    @SerializedName("thumbail_id") val thumbnailId: String?,
    val propietario: JsonElement,
    val fecha: String?,
    @SerializedName("video_del_podcast") val videoUrl: String?

)

data class FeaturedMedia(@SerializedName("source_url") val sourceUrl: String)

data class Rendered(val rendered: String)
