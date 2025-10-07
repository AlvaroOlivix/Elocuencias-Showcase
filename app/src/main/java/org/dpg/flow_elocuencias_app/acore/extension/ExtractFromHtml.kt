package org.dpg.flow_elocuencias_app.acore.extension

fun String.extractAudioUrlJsoup(): String? {
    return try {
        val doc = org.jsoup.Jsoup.parse(this)
        doc.selectFirst("audio source")?.attr("src")
    } catch (e: Exception) {
        null
    }
}
