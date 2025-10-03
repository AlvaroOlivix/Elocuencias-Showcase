package org.dpg.flow_elocuencias_app.podcast.presentation.adapter

import androidx.core.text.HtmlCompat
import androidx.recyclerview.widget.RecyclerView
import org.dpg.flow_elocuencias_app.core.extension.loadUrl
import org.dpg.flow_elocuencias_app.databinding.ItemPodcastBinding
import org.dpg.flow_elocuencias_app.podcast.domain.Podcast

class PodcastViewHolder(private val binding: ItemPodcastBinding): RecyclerView.ViewHolder(binding.root) {
    fun bind(podcast: Podcast){
        binding.apply {
            tvTitle.text = podcast.title
            tvDate.text = podcast.publishDate
            tvDescription.text = HtmlCompat.fromHtml(podcast.description, HtmlCompat.FROM_HTML_MODE_LEGACY)

            imgPodcast.loadUrl(podcast.imageUrl)
        }
    }
}