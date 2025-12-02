package org.dpg.flow_elocuencias_app.podcast.data.remote

import com.google.gson.JsonElement
import com.google.gson.annotations.JsonAdapter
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
    val category: List<Int> = emptyList(),
    val link: String
)

data class Term(
    val id: Int,
    val name: String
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
    val name: String?,
    @SerializedName("Descripcion") val description: String?,
    val audio: String?,
    @SerializedName("media_id") val mediaId: String?,
    @SerializedName("thumbail_id") val thumbnailId: String?,
    val owner: JsonElement,
    val date: String?,
    @SerializedName("video_del_podcast") val videoUrl: String?,
    @SerializedName("canal_relacionado")
    @JsonAdapter(CanalRelacionadoAdapter::class)
    val channelIdList: List<Int> = emptyList()
)

data class FeaturedMedia(@SerializedName("source_url") val sourceUrl: String)

data class Rendered(val rendered: String)
