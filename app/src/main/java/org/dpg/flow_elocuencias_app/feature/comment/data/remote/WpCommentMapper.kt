package org.dpg.flow_elocuencias_app.feature.comment.data.remote

import org.dpg.flow_elocuencias_app.feature.comment.domain.Comment

fun WpComment.toDomain(): Comment {
    return Comment(
        id = this.id,
        podcastId = this.podcastId,
        authorName = this.authorName.ifBlank { "Anonymous" },
        content = this.content.rendered,
        date = this.date
    )
}
