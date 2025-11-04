package org.dpg.flow_elocuencias_app.feature.channel.presentation.adapter

import androidx.recyclerview.widget.RecyclerView
import org.dpg.flow_elocuencias_app.feature.channel.domain.Channel
import org.dpg.flow_elocuencias_app.core.extension.loadUrl
import org.dpg.flow_elocuencias_app.databinding.ItemChannelBinding

class ChannelViewHolder(
    private val binding: ItemChannelBinding
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(channel: Channel, logotipoCanalId: Int?) {
        binding.nameC.text = channel.title

        val logoUrl = logotipoCanalId?.let { id ->
            "https://elocuencias.com/wp-content/uploads/$id.jpg"
        }
        binding.imgC.loadUrl(logoUrl)

    }
}
