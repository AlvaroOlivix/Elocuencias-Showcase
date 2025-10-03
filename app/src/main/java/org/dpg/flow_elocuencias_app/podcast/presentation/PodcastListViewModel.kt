package org.dpg.flow_elocuencias_app.podcast.presentation

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import org.dpg.flow_elocuencias_app.podcast.data.PodcastDataRepository
import org.dpg.flow_elocuencias_app.podcast.data.remote.PodcastDataSource
import org.dpg.flow_elocuencias_app.podcast.domain.GetPodcastListUseCase
import org.dpg.flow_elocuencias_app.podcast.domain.Podcast
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class PodcastListViewModel() : ViewModel() {

    private val repository = PodcastDataRepository(PodcastDataSource)
    private val getPodcastListUseCase = GetPodcastListUseCase(repository)

    private val _uiState = MutableLiveData(UiState())
    val uiState: LiveData<UiState> get() = _uiState

    fun loadPodcasts(page: Int = 1) {
        Log.d("PodcastVM", "Iniciando carga de podcasts, página $page")
        _uiState.value = UiState(isLoading = true)

        viewModelScope.launch(Dispatchers.IO) {
            delay(1000)
            try {
                val (podcasts, totalPages) = getPodcastListUseCase(page)

                // Log de todos los podcasts recibidos
                Log.d("PodcastVM", "Recibidos ${podcasts.size} podcasts de $totalPages páginas")
                podcasts.forEach { podcast ->
                    Log.d("PodcastVM", "Podcast -> id:${podcast.id}, title:${podcast.title}")
                }

                _uiState.postValue(
                    UiState(
                        podcasts = podcasts,
                        totalPages = totalPages,
                        isLoading = false
                    )
                )
            } catch (e: Exception) {
                Log.e("PodcastVM", "Error cargando podcasts: ${e.message}")
                _uiState.postValue(UiState(error = e.message))
            }
        }
    }

    data class UiState(
        val isLoading: Boolean = false,
        val podcasts: List<Podcast> = emptyList(),
        val currentPage: Int = 1,
        val totalPages: Int = 1,
        val error: String? = null
    )
}
