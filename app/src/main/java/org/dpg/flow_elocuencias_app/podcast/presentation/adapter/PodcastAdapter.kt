package org.dpg.flow_elocuencias_app.podcast.presentation.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import org.dpg.flow_elocuencias_app.databinding.ItemPodcastBinding
import org.dpg.flow_elocuencias_app.podcast.domain.Podcast

class PodcastAdapter(val setOnClickListener: (Podcast) -> Unit) :
    ListAdapter<Podcast, PodcastViewHolder>(PodcastDiffCallback()) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PodcastViewHolder {
        val binding = ItemPodcastBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PodcastViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: PodcastViewHolder,
        position: Int
    ) {
        val podcast = getItem(position)
        holder.bind(podcast, setOnClickListener)
    }
}