package org.dpg.flow_elocuencias_app.feature.channel.data.remote

import com.google.gson.annotations.SerializedName
import org.dpg.flow_elocuencias_app.podcast.data.remote.Rendered

data class WpChannel(
    val id: Int,
    @SerializedName("title")
    val title: Rendered,
    val acf: AcfChannel?,
    val link: String,
)

data class AcfChannel(
    @SerializedName("logotipo_canal") val logotypeChannelId: Int?
)
