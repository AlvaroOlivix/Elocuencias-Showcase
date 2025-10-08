package org.dpg.flow_elocuencias_app.acore.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import org.dpg.flow_elocuencias_app.podcast.data.local.PodcastDao
import org.dpg.flow_elocuencias_app.podcast.data.local.PodcastEntity
import org.dpg.flow_elocuencias_app.podcast.data.local.cache.CacheInfoDao
import org.dpg.flow_elocuencias_app.podcast.data.local.cache.CacheInfoEntity

@Database(entities = [PodcastEntity::class, CacheInfoEntity::class], version = 1, exportSchema = false)
@TypeConverters(Converters::class)
abstract class ElocuenciasDataBase : RoomDatabase() {
    abstract fun podcastDao(): PodcastDao
    abstract fun cacheInfoDao(): CacheInfoDao
}

