package org.dpg.flow_elocuencias_app.feature.channel.presentation

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.dpg.flow_elocuencias_app.core.domain.model.AppError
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
        _uiState.value = UiState(isLoading = true)
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val channel = getChannelByIdUseCase(channelId)
                val podcastList = getPodcastByChannelId(channelId)
                _uiState.postValue(
                    UiState(
                        podcasts = podcastList.reversed(),
                        channel = channel,
                        isLoading = false
                    )
                )
            } catch (e: Exception) {
                Log.e("ChannelDetailViewModel", "Error loading podcasts", e)
                _uiState.postValue(
                    UiState(
                        podcasts = emptyList(),
                        isLoading = false,
                        error = AppError.UnknownError
                    )
                )
            }
        }
    }

    data class UiState(
        val isLoading: Boolean = false,
        val error: AppError? = null,
        val podcasts: List<Podcast> = emptyList(),
        val channel: Channel? = null
    )
}