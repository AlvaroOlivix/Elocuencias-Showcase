package org.dpg.flow_elocuencias_app.podcast.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface PodcastDao {
    @Query("SELECT * FROM podcast_table ORDER BY date DESC")
    suspend fun getAllPodcasts(): List<PodcastEntity>

    @Query("SELECT * FROM podcast_table WHERE pageNumber = :page ORDER BY date DESC")
    suspend fun getPodcastsByPage(page: Int): List<PodcastEntity>

    @Query("SELECT * FROM podcast_table WHERE id = :id")
    suspend fun getPodcastById(id: Int): PodcastEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(vararg podcasts: PodcastEntity)



}