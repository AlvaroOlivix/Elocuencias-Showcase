package org.dpg.flow_elocuencias_app.feature.channel.presentation

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.dpg.flow_elocuencias_app.feature.channel.domain.Channel
import org.dpg.flow_elocuencias_app.feature.channel.domain.GetChannelByIdUseCase
import org.dpg.flow_elocuencias_app.podcast.domain.GetPodcastByChannelId
import org.dpg.flow_elocuencias_app.podcast.domain.Podcast
import org.koin.android.annotation.KoinViewModel

    @KoinViewModel
    class ChannelDetailViewModel(
        val getPodcastByChannelId: GetPodcastByChannelId,
        val getChannelByIdUseCase: GetChannelByIdUseCase
    ) : ViewModel() {

        private val _uiState = MutableLiveData(UiState())
        val uiState: LiveData<UiState> = _uiState

        fun loadPodcasts(channelId: Int) {
            viewModelScope.launch {
                _uiState.value = UiState(isLoading = true)
                try {
                    Log.d("ChannelDetailVM", "Cargando detalle del canal con id: $channelId")

                    val channel = getChannelByIdUseCase(channelId)
                    Log.d("ChannelDetailVM", "Canal recibido: $channel")

                    val podcastList = getPodcastByChannelId(channelId)

                    Log.d("ChannelDetailVM", "🎧 Podcasts recibidos (${podcastList.size}):")
                    podcastList.forEach { podcast ->
                        Log.d("ChannelDetailVM", "👉 ${podcast.id} - ${podcast.title}")
                    }

                    _uiState.value = UiState(
                        podcasts = podcastList,
                        channel = channel,
                        isLoading = false
                    )
                } catch (e: Exception) {
                    Log.e("ChannelDetailVM", "Error al cargar canal: ${e.message}", e)

                    _uiState.value = UiState(
                        podcasts = emptyList(),
                        isLoading = false,
                        error = e.message
                    )
                }
            }
        }

        data class UiState(
            val isLoading: Boolean = false,
            val error: String? = null,
            val podcasts: List<Podcast> = emptyList(),
            val channel: Channel? = null
        )
    }