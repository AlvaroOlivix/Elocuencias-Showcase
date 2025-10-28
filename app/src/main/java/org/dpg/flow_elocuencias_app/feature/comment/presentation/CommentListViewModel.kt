package org.dpg.flow_elocuencias_app.feature.comment.presentation

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.dpg.flow_elocuencias_app.feature.comment.domain.Comment
import org.dpg.flow_elocuencias_app.feature.comment.domain.GetCommentListUseCase
import org.koin.android.annotation.KoinViewModel

@KoinViewModel
class CommentListViewModel(val getCommentListUseCase: GetCommentListUseCase) : ViewModel() {

    private val _uiState = MutableLiveData<UiState>()
    val uiState: LiveData<UiState> = _uiState

    fun getCommentList(podcastId: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            val commentsLoaded = getCommentListUseCase(podcastId)
            _uiState.postValue(UiState(
                comments = commentsLoaded,
                isLoading = false
            ))
        }
    }

    data class UiState(
        val comments: List<Comment>,
        val isLoading: Boolean
    )
}