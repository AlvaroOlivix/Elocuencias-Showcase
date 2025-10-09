package org.dpg.flow_elocuencias_app.acore.extension

import android.widget.ImageView
import coil.load
import org.dpg.flow_elocuencias_app.R

fun ImageView.loadUrl(url: String?) {
    load(url) {
        crossfade(true)
        crossfade(500)
        placeholder(R.drawable.preload)
        error(R.drawable.preload)
    }
}