package org.dpg.flow_elocuencias_app.feature.channel.data.remote

import com.google.gson.annotations.SerializedName

data class WpChannel(
    val id: Int,
    val title: Rendered,
    val content: Rendered,
    @SerializedName("_embedded") val embedded: EmbeddedChannel?,
    val link: String
)

data class EmbeddedChannel(
    @SerializedName("wp:featuredmedia") val featuredMedia: List<FeaturedMedia>?
)

data class FeaturedMedia(
    @SerializedName("source_url") val sourceUrl: String?
)
data class Rendered(val rendered: String)

