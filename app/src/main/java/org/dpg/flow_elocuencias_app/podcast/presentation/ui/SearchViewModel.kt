package org.dpg.flow_elocuencias_app.podcast.presentation.ui

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.dpg.flow_elocuencias_app.core.domain.model.AppError
import org.dpg.flow_elocuencias_app.podcast.domain.Podcast
import org.dpg.flow_elocuencias_app.podcast.domain.SearchPodcastUseCase
import org.koin.android.annotation.KoinViewModel

@KoinViewModel
class SearchViewModel(val searchPodcastUseCase: SearchPodcastUseCase) : ViewModel() {
    private val _uistate = MutableLiveData<UiState>()
    val uiState: LiveData<UiState> get() = _uistate

    fun search(query: String) {
        try {
            viewModelScope.launch(Dispatchers.IO) {
                val result = searchPodcastUseCase.invoke(query)
                _uistate.postValue(
                    UiState(
                        isLoading = false,
                        podcasts = result
                    )
                )
            }
        } catch (e: Exception) {
            Log.e("SearchViewModel", "Error al buscar podcasts", e)
            _uistate.postValue(
                UiState(
                    isLoading = false,
                    error = AppError.UnknownError
                )
            )
        }
    }

    data class UiState(
        val isLoading: Boolean = false,
        val podcasts: List<Podcast> = emptyList(),
        val error: AppError? = null
    )
}