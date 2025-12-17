package org.dpg.flow_elocuencias_app.feature.channel.data.remote

import com.google.gson.annotations.JsonAdapter
import com.google.gson.annotations.SerializedName

data class WpChannel(
    val id: Int,
    val title: Rendered,
    val content: Rendered,
    val link: String,
    val acf: ChannelAcf? = null,
    val modified: String,
)

data class ChannelAcf(
    @SerializedName("logotipo_canal")
    @JsonAdapter(IntOrEmptyAdapter::class)
    val logoId: Int? = null,
    @SerializedName("imagen_de_fondo")
    @JsonAdapter(IntOrEmptyAdapter::class)
    val backgroundId: Int? = null
)

data class Rendered(val rendered: String)

data class WpMedia(
    val id: Int,
    @SerializedName("source_url") val sourceUrl: String? = null
)
