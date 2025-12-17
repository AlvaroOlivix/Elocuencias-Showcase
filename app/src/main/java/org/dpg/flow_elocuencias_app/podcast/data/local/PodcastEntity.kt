package org.dpg.flow_elocuencias_app.podcast.data.local

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import org.dpg.flow_elocuencias_app.feature.category.domain.Category

const val TABLE_NAME = "podcast_table"

@Entity(
    tableName = TABLE_NAME
)
data class PodcastEntity(
    @PrimaryKey @ColumnInfo(name = "id") val id: Int,
    @ColumnInfo(name = "title") val title: String,
    @ColumnInfo(name = "content") val content: String,
    @ColumnInfo(name = "date") val date: String,
    @ColumnInfo(name = "authorName") val authorName: String?,
    @ColumnInfo(name = "audioUrl") val audioUrl: String?,
    @ColumnInfo(name = "imageUrl") val imageUrl: String?,
    @ColumnInfo(name = "propietarios") val owner: String,
    val categories: List<Category>,
    val isRecommended: Boolean = false,
    @ColumnInfo(name = "mediaUrl") val mediaUrl: String? = null,
    @ColumnInfo(name = "canal_relacion") val channelIdList: List<Int> = emptyList(),
    @ColumnInfo(name = "mp3") val mp3: Int?,
    @ColumnInfo(name = "link") val link: String

)