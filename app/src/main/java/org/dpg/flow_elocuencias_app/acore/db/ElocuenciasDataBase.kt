package org.dpg.flow_elocuencias_app.acore.db

import androidx.room.Database
import androidx.room.RoomDatabase
import org.dpg.flow_elocuencias_app.podcast.data.local.PodcastDao
import org.dpg.flow_elocuencias_app.podcast.data.local.PodcastEntity

@Database(entities = [PodcastEntity::class], version = 1, exportSchema = false)
abstract class ElocuenciasDataBase : RoomDatabase() {
    abstract fun podcastDao(): PodcastDao
}

