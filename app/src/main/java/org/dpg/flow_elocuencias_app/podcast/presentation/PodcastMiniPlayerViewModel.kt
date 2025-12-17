package org.dpg.flow_elocuencias_app.podcast.presentation


import android.media.MediaPlayer
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.dpg.flow_elocuencias_app.core.domain.model.AppError
import org.dpg.flow_elocuencias_app.podcast.domain.Podcast
import org.dpg.flow_elocuencias_app.podcast.domain.ResolveAudioUrlUseCase
import org.koin.android.annotation.KoinViewModel

@KoinViewModel
class PodcastMiniPlayerViewModel(
    private val resolveAudioUrlUseCase: ResolveAudioUrlUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(PlayerUiState())
    val uiState: StateFlow<PlayerUiState> = _uiState
    private var mediaPlayer: MediaPlayer? = null
    private var progressJob: Job? = null

    fun playPodcast(podcast: Podcast) {
        val url = podcast.audioUrl
        if (_uiState.value.showingVideo) return
        if (url.isNullOrEmpty()) {
            return
        }

        val current = _uiState.value.currentPodcast
        if (current?.id != podcast.id) {
            _uiState.update {
                it.copy(
                    currentPodcast = podcast,
                    isPlaying = false,
                    progress = 0f,
                    currentPosition = 0,
                    duration = 0,
                    showMiniPlayer = true
                )
            }
            mediaPlayer?.release()
            mediaPlayer = MediaPlayer().apply {
                setDataSource(url)
                prepareAsync()
                setOnPreparedListener { mp ->
                    start()
                    startProgressUpdates()
                    _uiState.update { it.copy(isPlaying = true, duration = mp.duration) }
                }
                setOnCompletionListener {
                    _uiState.update { state ->
                        state.copy(isPlaying = false, progress = 0f, currentPosition = 0)
                    }
                    stopProgressUpdates()
                }
            }
        } else {
            togglePlayPause()
        }
    }


    fun togglePlayPause() {
        mediaPlayer?.let {
            if (it.isPlaying) it.pause() else it.start()
            _uiState.update { state -> state.copy(isPlaying = it.isPlaying) }
        }
    }

    fun seekTo(progress: Float) {
        mediaPlayer?.let { podcast ->
            val position = (podcast.duration * progress).toInt()
            podcast.seekTo(position)
            _uiState.update { it.copy(progress = progress) }
        }
    }

    private fun startProgressUpdates() {
        stopProgressUpdates()
        progressJob = viewModelScope.launch {
            while (true) {
                mediaPlayer?.let { player ->
                    val progress = if (player.duration > 0)
                        player.currentPosition / player.duration.toFloat()
                    else 0f

                    _uiState.update {
                        it.copy(
                            progress = progress,
                            currentPosition = player.currentPosition,
                            duration = player.duration
                        )
                    }
                }
                delay(500)
            }
        }
    }

    fun skipForward(seconds: Int = 10) {
        mediaPlayer?.let {
            val newPosition = (it.currentPosition + seconds * 1000).coerceAtMost(it.duration)
            it.seekTo(newPosition)
            _uiState.update { state ->
                state.copy(progress = newPosition / it.duration.toFloat())
            }
        }
    }

    fun skipBackward(seconds: Int = 10) {
        mediaPlayer?.let {
            val newPosition = (it.currentPosition - seconds * 1000).coerceAtLeast(0)
            it.seekTo(newPosition)
            _uiState.update { state ->
                state.copy(progress = newPosition / it.duration.toFloat())
            }
        }
    }

    fun prepareUIForPodcast() {
        _uiState.update { state ->
            state.copy(
                progress = 0f,
                currentPosition = 0,
                duration = 0
            )
        }
    }

    private fun stopProgressUpdates() {
        progressJob?.cancel()
        progressJob = null
    }

    override fun onCleared() {
        super.onCleared()
        mediaPlayer?.release()
        mediaPlayer = null
        stopProgressUpdates()
    }

    fun pausePodcast() {
        mediaPlayer?.pause()
        _uiState.update { it.copy(isPlaying = false) }
    }

    fun hideMiniPlayer() {
        _uiState.update {
            it.copy(
                showMiniPlayer = false,
                currentPodcast = null,
                isPlaying = false,
                progress = 0f
            )
        }
    }

    fun toggleVideo(podcast: Podcast) {
        _uiState.update { state ->
            state.copy(
                showingVideo = !state.showingVideo,
                videoUrl = podcast.mediaUrl
            )
        }
    }

    fun onPlayClicked(podcast: Podcast) {
        viewModelScope.launch {
            when {
                !podcast.audioUrl.isNullOrBlank() -> {
                    playPodcast(podcast)
                }
                podcast.mp3 != null -> {
                    val url = resolveAudioUrlUseCase(podcast.mp3)
                    if (!url.isNullOrBlank()) {
                        playPodcast(podcast.copy(audioUrl = url))
                    } else {
                        Log.w("PodcastVM", "Audio no disponible para podcast ${podcast.id}")
                    }
                }
                else -> Log.w("PodcastVM", "Audio no disponible para podcast ${podcast.id}")
            }
        }
    }


    data class PlayerUiState(
        val currentPodcast: Podcast? = null,
        val isPlaying: Boolean = false,
        val progress: Float = 0f,
        val showMiniPlayer: Boolean = false,
        val currentPosition: Int = 0,
        val duration: Int = 0,
        val showingVideo: Boolean = false,
        val videoUrl: String? = null,
        val error: AppError? = null
    )
}
