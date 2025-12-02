package org.dpg.flow_elocuencias_app.podcast.presentation

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.dpg.flow_elocuencias_app.core.domain.model.AppError
import org.dpg.flow_elocuencias_app.feature.category.domain.Category
import org.dpg.flow_elocuencias_app.feature.category.domain.GetCategoriesListUseCase
import org.dpg.flow_elocuencias_app.podcast.domain.GetLatestPodcastUseCase
import org.dpg.flow_elocuencias_app.podcast.domain.GetRecommendedPodcastUseCase
import org.dpg.flow_elocuencias_app.podcast.domain.Podcast
import org.koin.android.annotation.KoinViewModel


@KoinViewModel
class PodcastListViewModel(
    private val getCategoriasUseCase: GetCategoriesListUseCase,
    private val getLatestPodcastUseCase: GetLatestPodcastUseCase,
    private val getRecommendedUseCase: GetRecommendedPodcastUseCase
) : ViewModel() {
    private val _uiState = MutableLiveData(UiState())
    val uiState: LiveData<UiState> get() = _uiState
    private var firstLoadDone = false
    fun loadRecents() {

        if (!firstLoadDone) {
            _uiState.value = _uiState.value?.copy(isLoading = true)
        }
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val recents = getLatestPodcastUseCase()
                _uiState.postValue(
                    _uiState.value?.copy(
                        podcasts = recents, isLoading = false
                    )
                )
                firstLoadDone = true
            } catch (e: Exception) {
                Log.e("PodcastListViewModel", "Error loading recents", e)
                _uiState.postValue(
                    _uiState.value?.copy(
                        isLoading = false, error = AppError.UnknownError
                    )
                )
            }
        }
    }

    fun loadRecommended() {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val recommended = getRecommendedUseCase()
                _uiState.postValue(
                    _uiState.value?.copy(
                        podcasts = recommended
                    )
                )
            } catch (e: Exception) {
                Log.e("PodcastListViewModel", "Error loading recommended", e)
                _uiState.postValue(
                    _uiState.value?.copy(error = AppError.UnknownError)
                )
            }
        }
    }

    fun loadCategories() {
        _uiState.value = _uiState.value?.copy(isLoadingCategories = true)
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val categories = getCategoriasUseCase()
                categories.forEach { category ->
                    Log.d("PodcastViewModel", "Categoría:  ${category.id} - ${category.name}")
                }
                _uiState.postValue(
                    _uiState.value?.copy(
                        categories = categories, isLoadingCategories = false
                    )
                )
            } catch (e: Exception) {
                Log.e("PodcastViewModel", "Error loading categories", e)
                _uiState.postValue(
                    _uiState.value?.copy(
                        isLoadingCategories = false,
                        error = AppError.UnknownError
                    )
                )
            }
        }
    }

    data class UiState(
        val isLoading: Boolean = false,
        val podcasts: List<Podcast> = emptyList(),
        val fullList: List<Podcast> = emptyList(),
        val error: AppError? = null,
        val categories: List<Category> = emptyList(),
        val isLoadingCategories: Boolean = false
    )
}