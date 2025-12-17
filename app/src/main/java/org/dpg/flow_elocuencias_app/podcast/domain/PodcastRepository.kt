package org.dpg.flow_elocuencias_app.podcast.domain


interface PodcastRepository {


    suspend fun getAllPodcasts(): List<Podcast>
    suspend fun getRecentPodcasts(limit: Int = 30): List<Podcast>
    suspend fun getPodcastById(id: Int): Podcast
    suspend fun updateRecentPodcasts(limit: Int = 30)
    suspend fun getRecommendedPodcasts(): List<Podcast>
    suspend fun searchPodcasts(query: String): List<Podcast>
    suspend fun getPodcastByChannel(channelId: Int): List<Podcast>
    suspend fun resolveAudioUrl(mediaId: Int): String?

}