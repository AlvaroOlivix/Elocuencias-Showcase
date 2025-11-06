package org.dpg.flow_elocuencias_app.feature.channel.presentation.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import org.dpg.flow_elocuencias_app.feature.channel.domain.Channel
import org.dpg.flow_elocuencias_app.databinding.ItemChannelBinding

class ChannelAdapter(val onClick: (Channel) -> Unit) : ListAdapter<Channel, ChannelViewHolder>(ChannelDiffUtil()) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ChannelViewHolder {
        val binding = ItemChannelBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ChannelViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ChannelViewHolder,
        position: Int
    ) {
        val channel = getItem(position)
        holder.bind(channel, onClick)
    }
}