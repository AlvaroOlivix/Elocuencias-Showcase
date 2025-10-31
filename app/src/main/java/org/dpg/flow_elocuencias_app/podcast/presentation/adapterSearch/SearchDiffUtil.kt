package org.dpg.flow_elocuencias_app.podcast.presentation.adapterSearch

import androidx.recyclerview.widget.DiffUtil
import org.dpg.flow_elocuencias_app.podcast.domain.Podcast

class SearchDiffUtil : DiffUtil.ItemCallback<Podcast>() {
    override fun areItemsTheSame(
        oldItem: Podcast,
        newItem: Podcast
    ): Boolean {
        return oldItem.id == newItem.id
    }
    override fun areContentsTheSame(
        oldItem: Podcast,
        newItem: Podcast
    ): Boolean {
        return oldItem == newItem
    }
}