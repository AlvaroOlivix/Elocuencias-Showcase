package org.dpg.flow_elocuencias_app.podcast.data

import org.dpg.flow_elocuencias_app.podcast.data.remote.PodcastDataSource
import org.dpg.flow_elocuencias_app.podcast.domain.Podcast
import org.dpg.flow_elocuencias_app.podcast.domain.PodcastRepository


class PodcastDataRepository(private val remotedataSource: PodcastDataSource) : PodcastRepository {


    override suspend fun getPodcasts(page: Int): Pair<List<Podcast>,Int> {
        return remotedataSource.fetchPodcasts(page)
    }
}