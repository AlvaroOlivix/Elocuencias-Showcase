package org.dpg.flow_elocuencias_app.podcast.presentation

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.dpg.flow_elocuencias_app.core.domain.model.AppError
import org.dpg.flow_elocuencias_app.feature.comment.domain.GetCommentListUseCase
import org.dpg.flow_elocuencias_app.podcast.domain.GetPodcastByIdUseCase
import org.dpg.flow_elocuencias_app.podcast.domain.Podcast
import org.koin.android.annotation.KoinViewModel

@KoinViewModel
class PodcastDetailViewModel(
    val getPodcastByIdUseCase: GetPodcastByIdUseCase,
    val getCommentListUseCase: GetCommentListUseCase
) : ViewModel() {

    private val _uiState = MutableLiveData(UiState())
    val uiState: LiveData<UiState> = _uiState

    fun getPodcast(id: Int) {
        _uiState.value = UiState(isLoading = true)
        try {
            viewModelScope.launch(Dispatchers.IO) {
                val podcast = getPodcastByIdUseCase(id)
                val comments = getCommentListUseCase(id)
                val commentCount = comments.size

                _uiState.postValue(
                    UiState(
                        podcast = podcast,
                        commentCount = commentCount
                    )
                )
            }
        } catch (e: Exception) {
            Log.e("PodcastDetailViewModel", "Error loading podcast", e)
            _uiState.postValue(UiState(error = AppError.UnknownError))
        }
    }

    data class UiState(
        val podcast: Podcast? = null,
        val isLoading: Boolean = false,
        val commentCount: Int = 0,
        val error: AppError? = null
    )
}