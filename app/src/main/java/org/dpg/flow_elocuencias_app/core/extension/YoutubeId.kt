package org.dpg.flow_elocuencias_app.core.extension

fun String.extractYouTubeId(): String? {
    val regex = "v=([\\w-]+)".toRegex()
    return regex.find(this)?.groups?.get(1)?.value
}
