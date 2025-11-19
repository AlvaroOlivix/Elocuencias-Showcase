package org.dpg.flow_elocuencias_app.podcast.presentation.adapterSearch

import androidx.recyclerview.widget.RecyclerView
import org.dpg.flow_elocuencias_app.core.extension.loadLogo
import org.dpg.flow_elocuencias_app.databinding.ItemPodcastBinding
import org.dpg.flow_elocuencias_app.podcast.domain.Podcast

class SearchViewHolder(val binding: ItemPodcastBinding) : RecyclerView.ViewHolder(binding.root) {
    fun bind(podcast: Podcast, onClickListener: (Podcast) -> Unit) {

        binding.apply {
            tvTitle.text = podcast.title
            tvDescription.text = podcast.content
            imgPodcast.loadLogo(podcast.imageUrl)
            root.setOnClickListener {
                onClickListener(podcast)
            }
        }
    }
}