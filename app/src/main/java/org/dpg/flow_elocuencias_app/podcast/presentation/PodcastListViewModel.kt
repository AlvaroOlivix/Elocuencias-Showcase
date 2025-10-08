package org.dpg.flow_elocuencias_app.podcast.presentation

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.dpg.flow_elocuencias_app.categoria.domain.Category
import org.dpg.flow_elocuencias_app.categoria.domain.GetCategoriesListUseCase
import org.dpg.flow_elocuencias_app.podcast.domain.GetPodcastListUseCase
import org.dpg.flow_elocuencias_app.podcast.domain.Podcast
import org.koin.android.annotation.KoinViewModel


@KoinViewModel
class PodcastListViewModel(
    private val getPodcastListUseCase: GetPodcastListUseCase,
    private val getCategoriasUseCase: GetCategoriesListUseCase
) : ViewModel() {

    private val _uiState = MutableLiveData(UiState())
    val uiState: LiveData<UiState> get() = _uiState

    fun loadPodcasts() {
        _uiState.postValue(_uiState.value?.copy(isLoading = true))

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val pageData = getPodcastListUseCase()

                _uiState.postValue(
                    _uiState.value?.copy(
                        isLoading = false,
                        podcasts = pageData,
                                error = null
                    )
                )

            } catch (e: Exception) {
                _uiState.postValue(
                    _uiState.value?.copy(
                        isLoading = false,
                        error = e.message ?: "Error al cargar los podcasts"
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

