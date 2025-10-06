package org.dpg.flow_elocuencias_app.podcast.presentation

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.dpg.flow_elocuencias_app.podcast.domain.GetPodcastByIdUseCase
import org.dpg.flow_elocuencias_app.podcast.domain.Podcast
import org.koin.android.annotation.KoinViewModel

@KoinViewModel
class PodcastDetailViewModel(val getPodcastByIdUseCase: GetPodcastByIdUseCase) : ViewModel() {

    private val _uiState = MutableLiveData(UiState())
    val uiState: LiveData<UiState> = _uiState

    fun getPodcast(id: Int) {
        _uiState.value = UiState(isLoading = true)
        viewModelScope.launch(Dispatchers.IO) {
            val podcast = getPodcastByIdUseCase(id)
            _uiState.postValue(UiState(podcast = podcast))
            Log.d("PodcastViewModel", "podcast: $podcast")
        }

    }

    data class UiState(
        val podcast: Podcast? = null,
        val isLoading: Boolean = false,
    )
}