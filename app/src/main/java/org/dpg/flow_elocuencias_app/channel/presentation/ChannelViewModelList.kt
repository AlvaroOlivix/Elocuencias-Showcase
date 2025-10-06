package org.dpg.flow_elocuencias_app.channel.presentation

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.dpg.flow_elocuencias_app.channel.data.ChannelDataRepository
import org.dpg.flow_elocuencias_app.channel.data.remote.ChannelRemoteDataSource
import org.dpg.flow_elocuencias_app.channel.domain.Channel
import org.dpg.flow_elocuencias_app.channel.domain.GetChannelListUseCase
import org.koin.android.annotation.KoinViewModel


@KoinViewModel
class ChannelViewModelList( val getChannelListUseCase: GetChannelListUseCase): ViewModel() {

    private val _uiState = MutableLiveData(UiState())
    val uiState: LiveData<UiState> get() = _uiState

    fun loadChannels(pa: Int = 1) {
        Log.d("ChannelVM", "loadChannels() llamado")
        _uiState.value = UiState(isLoading = true)

        viewModelScope.launch(Dispatchers.IO) {
            try {

                val channels = getChannelListUseCase(pa) // List<Channel>
                channels.forEach { channel ->
                    Log.d("ChannelVM", "Channel ${channel.id} logotipo_canal: '${channel.acf.logotipoCanalId}'")
                }

                // Convertimos logotipo a Int? si es posible
                val channelsProcessed = channels.map { channel ->
                    val logoId = channel.acf.logotipoCanalId?.toIntOrNull()
                    channel.copy(
                        acf = channel.acf.copy(
                            logotipoCanalId = logoId?.toString() // opcional: si quieres seguir usando String
                        )
                    )
                }

                Log.d("ChannelVM", "Canales recibidos: ${channelsProcessed.size}")

                _uiState.postValue(UiState(channels = channelsProcessed, isLoading = false))
            } catch (e: Exception) {
                Log.e("ChannelVM", "Error cargando canales: ${e.message}")
                _uiState.postValue(UiState(error = e.message))
            }
        }
    }

    data class UiState(
        val isLoading: Boolean = false,
        val channels: List<Channel> = emptyList(),
        val error: String? = null
    )
}

