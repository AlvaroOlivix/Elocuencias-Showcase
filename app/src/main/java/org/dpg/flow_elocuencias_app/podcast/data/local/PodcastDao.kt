package org.dpg.flow_elocuencias_app.podcast.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface PodcastDao {
    @Query("SELECT * FROM podcast_table ORDER BY date DESC")
    suspend fun getAllPodcasts(): List<PodcastEntity>

    @Query("SELECT * FROM podcast_table WHERE id = :id")
    suspend fun getPodcastById(id: Int): PodcastEntity

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(vararg podcasts: PodcastEntity)

    @Query("SELECT * FROM podcast_table WHERE isRecommended = 1")
    suspend fun getRecommendedPodcasts(): List<PodcastEntity>

    @Query("UPDATE podcast_table SET isRecommended = 1 WHERE id IN (:ids)")
    suspend fun markAsRecommended(ids: List<Int>)

    @Query(
        """SELECT * FROM podcast_table 
        WHERE title LIKE '%' || :query || '%'
        OR content LIKE '%' || :query || '%'
        OR categories LIKE '%' || :query || '%'
        ORDER BY date DESC
    """
    )
    suspend fun searchPodcasts(query: String): List<PodcastEntity>

    @Query("SELECT * FROM podcast_table WHERE ',' || canal_relacion || ',' LIKE '%,' || :channelId || ',%'")
    suspend fun getPodcastByChannelId(channelId: Int): List<PodcastEntity>
}