package org.dpg.flow_elocuencias_app.feature.channel.presentation

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import org.dpg.flow_elocuencias_app.core.domain.model.AppError
import org.dpg.flow_elocuencias_app.feature.channel.domain.Channel
import org.dpg.flow_elocuencias_app.feature.channel.domain.GetChannelsSortedByPodcastUseCase
import org.dpg.flow_elocuencias_app.feature.channel.domain.SearchChannelsUseCase
import org.koin.android.annotation.KoinViewModel


@KoinViewModel
class ChannelListViewModel(
    private val getChannelsSortedByPodcastUseCase: GetChannelsSortedByPodcastUseCase,
    private val searchChannels: SearchChannelsUseCase
) : ViewModel() {

    private val _uiState = MutableLiveData<UiState>(UiState())
    val uiState: LiveData<UiState> = _uiState

    private val _searchResults = MutableLiveData<List<Channel>>(emptyList())
    val searchResults: LiveData<List<Channel>> = _searchResults

    fun loadChannels() {
        _uiState.value = UiState(isLoading = true)

        viewModelScope.launch(Dispatchers.IO) {
            try {
                getChannelsSortedByPodcastUseCase().collect { channels ->
                    _uiState.postValue(UiState(channels = channels, isLoading = false))
                }
            } catch (e: Exception) {
                Log.e("ChannelListViewModel", "Error loading channels", e)
                _uiState.postValue(UiState(isLoading = false, error = AppError.UnknownError))
            }
        }
    }


    fun search(query: String) {
        _searchResults.value = emptyList()

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val results = searchChannels(query).first()
                _searchResults.postValue(results)
            } catch (e: Exception) {
                Log.e("ChannelListViewModel", "Error searching channels", e)
                _searchResults.postValue(emptyList())
                Log.e("ChannelListViewModel", "Error searching channels", e)
                _uiState.postValue(
                    UiState(
                        channels = emptyList(),
                        error = AppError.UnknownError
                    )
                )
            }
        }
    }

    data class UiState(
        val isLoading: Boolean = false,
        val error: AppError? = null,
        val channels: List<Channel> = emptyList()
    )
}

