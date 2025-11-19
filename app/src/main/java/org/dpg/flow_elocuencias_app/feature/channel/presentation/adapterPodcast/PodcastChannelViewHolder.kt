package org.dpg.flow_elocuencias_app.feature.channel.presentation.adapterPodcast

import androidx.recyclerview.widget.RecyclerView
import org.dpg.flow_elocuencias_app.core.extension.formatDate
import org.dpg.flow_elocuencias_app.core.extension.loadLogo
import org.dpg.flow_elocuencias_app.databinding.ItemPodcastBinding
import org.dpg.flow_elocuencias_app.podcast.domain.Podcast

class PodcastChannelViewHolder(val binding: ItemPodcastBinding) :
    RecyclerView.ViewHolder(binding.root) {
    fun bind(podcast: Podcast, onPodcastClick: (Podcast) -> Unit) {

        binding.apply {
            imgPodcast.loadLogo(podcast.imageUrl)
            tvTitle.text = podcast.title
            tvDescription.text = formatDate(podcast.date)
            root.setOnClickListener {
                onPodcastClick(podcast)
            }
        }
    }
}