package org.dpg.flow_elocuencias_app.feature.channel.presentation.adapter

import androidx.recyclerview.widget.DiffUtil
import org.dpg.flow_elocuencias_app.feature.channel.domain.Channel

class ChannelDiffUtil : DiffUtil.ItemCallback<Channel>() {
    override fun areItemsTheSame(
        oldItem: Channel,
        newItem: Channel
    ): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(
        oldItem: Channel,
        newItem: Channel
    ): Boolean {
        return oldItem == newItem
    }
}