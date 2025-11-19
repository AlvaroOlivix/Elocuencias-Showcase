package org.dpg.flow_elocuencias_app.podcast.presentation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.findNavController
import kotlinx.coroutines.launch
import org.dpg.flow_elocuencias_app.R
import org.dpg.flow_elocuencias_app.core.extension.loadLogo
import org.dpg.flow_elocuencias_app.databinding.FragmentPodcastMiniPlayerBinding
import org.koin.androidx.viewmodel.ext.android.activityViewModel

class PodcastMiniPlayerFragment : Fragment() {

    private var _binding: FragmentPodcastMiniPlayerBinding? = null
    private val binding get() = _binding!!
    private val viewModel: PodcastMiniPlayerViewModel by activityViewModel()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPodcastMiniPlayerBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setUpObserver()
        setupListeners()
        binding.miniTitle.isSelected = true

    }

    private fun setUpObserver() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.uiState.collect { state ->
                val podcast = state.currentPodcast ?: return@collect
                binding.apply {
                    miniTitle.text = podcast.title
                    miniTitle.isSelected = !state.isPlaying
                    miniImage.loadLogo(podcast.imageUrl)
                    playPause.icon = ContextCompat.getDrawable(
                        requireContext(),
                        if (state.isPlaying) R.drawable.ic_pause else R.drawable.ic_play_o
                    )
                    miniProgress.progress = (state.progress * 100).toInt()
                }
            }
        }
    }

    private fun setupListeners() {
        binding.apply {
            // Play/Pause
            playPause.setOnClickListener {
                viewModel.togglePlayPause()
            }
            miniPlayerRoot.setOnClickListener {
                val podcast = viewModel.uiState.value.currentPodcast ?: return@setOnClickListener
                val navController = requireActivity().findNavController(R.id.nav_host_fragment)
                // Navegar usando el ID del fragment de detalle y pasando argumentos
                val bundle = bundleOf("podcastId" to podcast.id)
                navController.navigate(R.id.fragmentPodcastDetail, bundle)
            }
            closePlayer.setOnClickListener {
                viewModel.pausePodcast()
                viewModel.hideMiniPlayer()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
