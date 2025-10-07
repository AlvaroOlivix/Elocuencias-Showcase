package org.dpg.flow_elocuencias_app.podcast.presentation
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import org.dpg.flow_elocuencias_app.podcast.domain.GetPodcastListUseCase
import org.dpg.flow_elocuencias_app.podcast.domain.Podcast
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.koin.android.annotation.KoinViewModel


@KoinViewModel
class PodcastListViewModel(
    private val getPodcastListUseCase: GetPodcastListUseCase
) : ViewModel() {

    private val _uiState = MutableLiveData(UiState())
    val uiState: LiveData<UiState> get() = _uiState

    fun loadPodcasts(page: Int = 1) {
        _uiState.postValue(_uiState.value?.copy(isLoading = true, error = null))

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val podcasts = getPodcastListUseCase(page)

                _uiState.postValue(
                    _uiState.value?.copy(
                        isLoading = false,
                        podcasts = podcasts,
                        currentPage = page,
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

    data class UiState(
        val isLoading: Boolean = false,
        val podcasts: List<Podcast> = emptyList(),
        val currentPage: Int = 1,
        val error: String? = null
    )
}
