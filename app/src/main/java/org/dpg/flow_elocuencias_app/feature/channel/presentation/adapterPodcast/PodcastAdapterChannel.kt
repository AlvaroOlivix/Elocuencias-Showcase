package org.dpg.flow_elocuencias_app.feature.channel.presentation.adapterPodcast

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import org.dpg.flow_elocuencias_app.databinding.ItemPodcastBinding
import org.dpg.flow_elocuencias_app.podcast.domain.Podcast

class PodcastAdapterChannel(val onPodcastClick: (Podcast) -> Unit) :
    ListAdapter<Podcast, PodcastChannelViewHolder>(PodcastDiffCallback()) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PodcastChannelViewHolder {
        val binding = ItemPodcastBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return PodcastChannelViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: PodcastChannelViewHolder,
        position: Int
    ) {
        val podcast = getItem(position)
        holder.bind(podcast, onPodcastClick)
    }
}