package org.dpg.flow_elocuencias_app.core.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import org.dpg.flow_elocuencias_app.feature.channel.data.local.room.ChannelDao
import org.dpg.flow_elocuencias_app.feature.channel.data.local.room.ChannelEntity
import org.dpg.flow_elocuencias_app.podcast.data.local.PodcastDao
import org.dpg.flow_elocuencias_app.podcast.data.local.PodcastEntity
import org.dpg.flow_elocuencias_app.podcast.data.local.cache.CacheInfoDao
import org.dpg.flow_elocuencias_app.podcast.data.local.cache.CacheInfoEntity

@Database(
    entities = [PodcastEntity::class, CacheInfoEntity::class, ChannelEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class ElocuenciasDataBase : RoomDatabase() {
    abstract fun podcastDao(): PodcastDao
    abstract fun cacheInfoDao(): CacheInfoDao
    abstract fun channelDao(): ChannelDao
}

