package org.dpg.flow_elocuencias_app.feature.channel.data.local.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ChannelDao {
    @Query("SELECT * FROM channels")
     fun getAllChannels(): Flow<List<ChannelEntity>>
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
    fun searchChannels(query: String): Flow<List<ChannelEntity>>
}