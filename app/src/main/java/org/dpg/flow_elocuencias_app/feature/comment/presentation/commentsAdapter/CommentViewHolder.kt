package org.dpg.flow_elocuencias_app.feature.comment.presentation.commentsAdapter

import android.view.View
import androidx.core.text.HtmlCompat
import androidx.recyclerview.widget.RecyclerView
import org.dpg.flow_elocuencias_app.core.extension.formatDate
import org.dpg.flow_elocuencias_app.databinding.ItemCommentBinding
import org.dpg.flow_elocuencias_app.feature.comment.domain.Comment

class CommentViewHolder(val binding: ItemCommentBinding) : RecyclerView.ViewHolder(binding.root) {


    fun bind(comment: Comment) {
        binding.apply {
            textDate.text = formatDate(comment.date)
            textAuthor.text = comment.authorName
            val cleanText = HtmlCompat.fromHtml(comment.content, HtmlCompat.FROM_HTML_MODE_LEGACY)
                .toString()
                .trim()
            textContent.text = cleanText
            textContent.post {
                if (textContent.lineCount > 3) {
                    textContent.maxLines = 3
                    readMore.visibility = View.VISIBLE
                } else {
                    textContent.maxLines = Integer.MAX_VALUE
                    readMore.visibility = View.GONE
                }
            }
        }
    }
}