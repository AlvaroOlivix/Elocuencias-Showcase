package org.dpg.flow_elocuencias_app.channel.presentation.adapter

import androidx.recyclerview.widget.RecyclerView
import org.dpg.flow_elocuencias_app.channel.domain.Channel
import org.dpg.flow_elocuencias_app.acore.extension.loadUrl
import org.dpg.flow_elocuencias_app.databinding.ItemChannelBinding

class ChannelViewHolder(
    private val binding: ItemChannelBinding
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(channel: Channel, logotipoCanalId: String?) {
        binding.nameC.text = channel.title.rendered


        val logoUrl = logotipoCanalId?.let { id ->
            "https://elocuencias.com/wp-content/uploads/$id.jpg"
        }
        binding.imgC.loadUrl(logoUrl)

    }
}
