package org.dpg.flow_elocuencias_app.podcast.presentation.adapterSearch

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import org.dpg.flow_elocuencias_app.databinding.ItemPodcastBinding
import org.dpg.flow_elocuencias_app.podcast.domain.Podcast

class SearchAdapter(
    private val podcastClickListener: (Podcast) -> Unit
) : ListAdapter<Podcast, SearchViewHolder>(SearchDiffUtil()) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): SearchViewHolder {
        val binding = ItemPodcastBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return SearchViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: SearchViewHolder,
        position: Int
    ) {
        val podcast = getItem(position)
        holder.bind(podcast, podcastClickListener)


    }
}