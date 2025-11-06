package org.dpg.flow_elocuencias_app.feature.channel.presentation.adapter

import androidx.recyclerview.widget.RecyclerView
import org.dpg.flow_elocuencias_app.feature.channel.domain.Channel
import org.dpg.flow_elocuencias_app.core.extension.loadUrl
import org.dpg.flow_elocuencias_app.databinding.ItemChannelBinding

class ChannelViewHolder(
    private val binding: ItemChannelBinding
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(channel: Channel, onCLick: (Channel) -> Unit) {
        binding.apply {
            nameC.text = channel.title
            imgC.loadUrl(channel.logoUrl)
            root.setOnClickListener {
                onCLick(channel)
            }
        }
    }
}
