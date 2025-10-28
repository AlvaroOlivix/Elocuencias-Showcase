package org.dpg.flow_elocuencias_app.feature.comment.presentation.commentsAdapter

import androidx.recyclerview.widget.DiffUtil
import org.dpg.flow_elocuencias_app.feature.comment.domain.Comment

class CommentDiffUtil: DiffUtil.ItemCallback<Comment>() {
    override fun areItemsTheSame(
        oldItem: Comment,
        newItem: Comment
    ): Boolean {
        TODO("Not yet implemented")
    }

    override fun areContentsTheSame(
        oldItem: Comment,
        newItem: Comment
    ): Boolean {
        TODO("Not yet implemented")
    }
}