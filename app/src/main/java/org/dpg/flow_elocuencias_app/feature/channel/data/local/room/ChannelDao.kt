package org.dpg.flow_elocuencias_app.feature.channel.data.local.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface ChannelDao {
    @Query("SELECT * FROM channels")
    suspend fun getAllChannels(): List<ChannelEntity>
    @Query("SELECT * FROM channels WHERE id = :id")
    suspend fun getChannelById(id: Int): ChannelEntity

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChannels(vararg channel: ChannelEntity)

    @Query(
        """SELECT * FROM channels 
        WHERE title LIKE '%' || :query || '%'
        OR description LIKE '%' || :query || '%'
        ORDER BY id DESC
    """
    )
    suspend fun searchChannels(query: String): List<ChannelEntity>
}