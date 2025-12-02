package org.dpg.flow_elocuencias_app.feature.comment.presentation

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.dpg.flow_elocuencias_app.core.domain.model.AppError
import org.dpg.flow_elocuencias_app.feature.comment.data.remote.NewComment
import org.dpg.flow_elocuencias_app.feature.comment.domain.Comment
import org.dpg.flow_elocuencias_app.feature.comment.domain.CreateCommentUseCase
import org.dpg.flow_elocuencias_app.feature.comment.domain.GetCommentListUseCase
import org.koin.android.annotation.KoinViewModel

@KoinViewModel
class CommentListViewModel(
    val getCommentListUseCase: GetCommentListUseCase,
    val createCommentUseCase: CreateCommentUseCase
) : ViewModel() {

    private val _uiState = MutableLiveData<UiState>()
    val uiState: LiveData<UiState> = _uiState

    fun getCommentList(podcastId: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val commentsLoaded = getCommentListUseCase(podcastId)
                _uiState.postValue(
                    UiState(
                        comments = commentsLoaded
                    )
                )
            } catch (e: Exception) {
                Log.e("CommentListViewModel", "Error loading comments", e)
                _uiState.postValue(UiState(error = AppError.UnknownError))
            }
        }
    }
    fun sendComment(newComment: NewComment) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val createdComment = createCommentUseCase(newComment)
                val currentList = _uiState.value?.comments.orEmpty()
                _uiState.postValue(
                    _uiState.value?.copy(
                        comments = listOf(createdComment) + currentList
                    ) ?: UiState(comments = listOf(createdComment))
                )
                getCommentList(newComment.podcastId)
            } catch (e: Exception) {
                Log.e("CommentTest", "Error al enviar comentario", e)
            }
        }
    }


    data class UiState(
        val comments: List<Comment> = emptyList(),
        val isLoading: Boolean = false,
        val error: AppError? = null
    )
}