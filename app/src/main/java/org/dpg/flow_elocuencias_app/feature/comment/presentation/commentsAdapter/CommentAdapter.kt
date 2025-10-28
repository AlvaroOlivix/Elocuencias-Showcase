package org.dpg.flow_elocuencias_app.feature.comment.presentation.commentsAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import org.dpg.flow_elocuencias_app.databinding.ItemCommentBinding
import org.dpg.flow_elocuencias_app.feature.comment.domain.Comment

class CommentAdapter : ListAdapter<Comment, CommentViewHolder>(CommentDiffUtil()) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CommentViewHolder {
        val binding = ItemCommentBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CommentViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: CommentViewHolder,
        position: Int
    ) {
        val comment = getItem(position)
        holder.bind(comment)
    }
}