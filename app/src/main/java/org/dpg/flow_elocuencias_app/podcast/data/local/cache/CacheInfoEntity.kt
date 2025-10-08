package org.dpg.flow_elocuencias_app.podcast.data.local.cache

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

const val TABLE_NAME = "cache_info"

@Entity(tableName = TABLE_NAME)
data class CacheInfoEntity(
    @PrimaryKey @ColumnInfo(name = "tableKey") val tableKey: String,
    val lastUpdated: Long
)
