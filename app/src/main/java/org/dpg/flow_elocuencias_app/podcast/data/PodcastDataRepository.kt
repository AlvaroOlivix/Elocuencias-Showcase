package org.dpg.flow_elocuencias_app.podcast.data

import android.util.Log
import org.dpg.flow_elocuencias_app.podcast.data.local.DbPodcastDataSource
import org.dpg.flow_elocuencias_app.podcast.data.local.toDomain
import org.dpg.flow_elocuencias_app.podcast.data.local.toEntity
import org.dpg.flow_elocuencias_app.podcast.data.remote.PodcastDataSource
import org.dpg.flow_elocuencias_app.podcast.domain.Podcast
import org.dpg.flow_elocuencias_app.podcast.domain.PodcastRepository
import org.koin.core.annotation.Single


@Single
class PodcastDataRepository(
    private val remoteDataSource: PodcastDataSource,
    private val localDataSource: DbPodcastDataSource
) : PodcastRepository {
    private val cacheTTL = 60000
    private val pageSize = 20
    override suspend fun getPodcastsByPage(page: Int): List<Podcast> {
        val now = System.currentTimeMillis()
        val cached = localDataSource.getAllByPage(page)
        val lastUpdate = cached.maxOfOrNull { it.lastUpdated } ?: 0

        return if (cached.isNotEmpty() && now - lastUpdate < cacheTTL) {
            Log.d("PodcastRepo", "✅ Usando caché local (página $page)")
            cached.map { it.toDomain() }
        } else {
            Log.d("PodcastRepo", "🌐 Solicitando podcasts de API (página $page)")
            val response = remoteDataSource.fetchPodcasts(page, pageSize)
            val entities = response.map { it.toEntity(now, page) }

            // Guardar en Room
            localDataSource.saveAll(entities)

            entities.map { it.toDomain() }
        }
    }

    override suspend fun getPodcastById(id: Int): Podcast {
        return localDataSource.getPodcastById(id)?.toDomain() ?: remoteDataSource.fetchPodcastById(id)
    }
}
