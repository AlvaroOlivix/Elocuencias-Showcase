package org.dpg.flow_elocuencias_app.core.extension

import androidx.core.text.HtmlCompat

fun String.htmlFormat(): String {
    var text = this

    repeat(2) {
        val decoded = HtmlCompat.fromHtml(
            text,
            HtmlCompat.FROM_HTML_MODE_LEGACY
        ).toString()

        if (decoded == text) return decoded
        text = decoded
    }

    return text
}
