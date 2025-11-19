package org.dpg.flow_elocuencias_app.feature.channel.data.remote

import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import org.dpg.flow_elocuencias_app.feature.channel.domain.Channel
import org.koin.core.annotation.Single
import retrofit2.HttpException

@Single
class ChannelRemoteDataSource(val api: WordPressApiChannel) {
    suspend fun fetchChannels(page: Int, perPage: Int): Pair<List<Channel>, Int?> {
        val response = api.getChannels(page = page, perPage = perPage)

        if (!response.isSuccessful) {
            throw HttpException(response)
        }

        val wpList = response.body() ?: emptyList()

        val totalPages = response.headers()["X-WP-TotalPages"]?.toIntOrNull()
        val channels = coroutineScope {
            wpList.map { wp ->
                async {
                    val logoUrl = wp.acf?.logoId?.let { id ->
                        try { getMedia(id).sourceUrl } catch (_: Exception) { null }
                    }

                    val background = wp.acf?.backgroundId?.let { id ->
                        try {
                            getMedia(id).sourceUrl
                        } catch (_: Exception) {
                            null
                        }
                    }
                    wp.toDomain(logoUrl =logoUrl,backgroundUrl = background)
                }
            }.awaitAll()
        }
        return channels to totalPages
    }
    suspend fun getMedia(id: Int): WpMedia = api.getMedia(id)
}