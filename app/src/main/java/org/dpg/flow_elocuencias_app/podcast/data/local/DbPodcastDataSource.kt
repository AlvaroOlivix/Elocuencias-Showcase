package org.dpg.flow_elocuencias_app.podcast.data.local


import org.koin.core.annotation.Single

@Single
class DbPodcastDataSource(private val podcastDao: PodcastDao) {


    suspend fun getAllByPage(page: Int): List<PodcastEntity>{
        return podcastDao.getPodcastsByPage(page)
    }

    suspend fun saveAll(podcasts: List<PodcastEntity>) {
        podcastDao.insertAll(*podcasts.toTypedArray())
    }
    suspend fun getPodcastById(id: Int): PodcastEntity? {
        return podcastDao.getPodcastById(id)
    }
}