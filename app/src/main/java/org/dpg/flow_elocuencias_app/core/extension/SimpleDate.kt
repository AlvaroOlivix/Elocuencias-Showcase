package org.dpg.flow_elocuencias_app.core.extension

import java.text.SimpleDateFormat
import java.util.Locale

fun formatDate(date: String): String {
    val inputFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault())
    val dateF = inputFormat.parse(date)
    val outputFormat = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
    return dateF?.let { outputFormat.format(it) } ?: date
}
fun String.toDateMillis(): Long {
    return try {
        val inputFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault())
        inputFormat.parse(this)?.time ?: 0L
    } catch (e: Exception) {
        0L
    }
}
