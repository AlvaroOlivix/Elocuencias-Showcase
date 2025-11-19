package org.dpg.flow_elocuencias_app.core.extension

import android.widget.ImageView
import coil.load
import org.dpg.flow_elocuencias_app.R

fun ImageView.loadBackground(url: String?) {
    load(url) {
        crossfade(true)
        crossfade(500)
        placeholder(R.drawable.preload_large)
        error(R.drawable.preload_large)
    }
}
fun ImageView.loadLogo(url: String?) {
    load(url) {
        crossfade(true)
        crossfade(500)
        placeholder(R.drawable.preload)
        error(R.drawable.preload)
    }
}