package org.dpg.flow_elocuencias_app.podcast.presentation

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.dpg.flow_elocuencias_app.feature.category.domain.Category
import org.dpg.flow_elocuencias_app.feature.category.domain.GetCategoriesListUseCase
import org.dpg.flow_elocuencias_app.podcast.domain.GetLatestPodcastUseCase
import org.dpg.flow_elocuencias_app.podcast.domain.GetPodcastListUseCase
import org.dpg.flow_elocuencias_app.podcast.domain.GetRecommendedPodcastUseCase
import org.dpg.flow_elocuencias_app.podcast.domain.Podcast
import org.koin.android.annotation.KoinViewModel


@KoinViewModel
class PodcastListViewModel(
    private val getPodcastListUseCase: GetPodcastListUseCase,
    private val getCategoriasUseCase: GetCategoriesListUseCase,
    private val getLatestPodcastUseCase: GetLatestPodcastUseCase,
    private val getRecommendedUseCase: GetRecommendedPodcastUseCase
) : ViewModel() {

    private val _uiState = MutableLiveData(UiState())
    val uiState: LiveData<UiState> get() = _uiState

    fun loadPodcasts() {
        _uiState.value = _uiState.value?.copy(isLoading = true)

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val podcasts = getPodcastListUseCase()
                Log.d("PodcastViewModel", "Podcasts: ${podcasts.size}")
                _uiState.postValue(
                    _uiState.value?.copy(
                        podcasts = podcasts,
                        isLoading = false,
                        error = null
                    )
                )
            } catch (e: Exception) {
                _uiState.postValue(
                    _uiState.value?.copy(
                        isLoading = false,
                        error = e.message ?: "Error al cargar podcasts"
                    )
                )
            }
        }
    }

    fun loadRecents() {
        _uiState.value = _uiState.value?.copy(isLoading = true)

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val recents = getLatestPodcastUseCase()
                _uiState.postValue(
                    _uiState.value?.copy(
                        isLoading = false,
                        podcasts = recents
                    )
                )
            } catch (e: Exception) {
                _uiState.postValue(
                    _uiState.value?.copy(
                        isLoading = false,
                        error = e.message
                    )
                )
            }
        }
    }

    fun loadRecommended() {
        _uiState.value = _uiState.value?.copy(isLoading = true)

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val recommended = getRecommendedUseCase()
                _uiState.postValue(
                    _uiState.value?.copy(
                        podcasts = recommended,
                        isLoading = false
                    )
                )
            } catch (e: Exception) {
                _uiState.postValue(
                    _uiState.value?.copy(
                        isLoading = false,
                        error = e.message
                    )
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
                        categories = categories,
                        isLoadingCategories = false
                    )
                )
            } catch (e: Exception) {
                _uiState.postValue(
                    _uiState.value?.copy(
                        isLoadingCategories = false,
                        error = e.message ?: "Error al cargar las categorías"
                    )
                )
            }
        }
    }

    data class UiState(
        val isLoading: Boolean = false,
        val podcasts: List<Podcast> = emptyList(),
        val error: String? = null,
        val categories: List<Category> = emptyList(),
        val isLoadingCategories: Boolean = false
    )
}

