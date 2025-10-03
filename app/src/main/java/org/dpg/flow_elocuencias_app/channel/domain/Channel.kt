package org.dpg.flow_elocuencias_app.channel.domain

import com.google.gson.annotations.SerializedName

data class Channel(
    val id: Int,
    val slug: String,
    @SerializedName("title")
    val title: Title,
    val acf: Acf,
    val link: String
)

data class Title(val rendered: String)

data class Acf(
    @SerializedName("logotipo_canal")
    val logotipoCanalId: String?
)
