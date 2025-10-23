package org.dpg.flow_elocuencias_app.podcast.presentation

import android.content.res.Resources
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.SeekBar
import android.widget.Toast
import androidx.appcompat.content.res.AppCompatResources.getDrawable
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.navArgs
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import kotlinx.coroutines.launch
import org.dpg.flow_elocuencias_app.R
import org.dpg.flow_elocuencias_app.core.extension.loadUrl
import org.dpg.flow_elocuencias_app.core.extension.toTimeString
import org.dpg.flow_elocuencias_app.databinding.FragmentPodcastDetailBinding
import org.dpg.flow_elocuencias_app.podcast.domain.Podcast
import org.koin.androidx.viewmodel.ext.android.activityViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel


class PodcastDetailFragment : BottomSheetDialogFragment() {

    private var _binding: FragmentPodcastDetailBinding? = null
    private val binding get() = _binding!!
    private val args: PodcastDetailFragmentArgs by navArgs()
    private val viewModel: PodcastDetailViewModel by viewModel()
    private val globalViewModel: PodcastMiniPlayerViewModel by activityViewModel()

    private var currentDetailPodcast: Podcast? = null
    private var localProgress = 0f
    private var localDuration = 0


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPodcastDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onStart() {
        super.onStart()

        val bottomSheet = dialog?.findViewById<FrameLayout>(
            com.google.android.material.R.id.design_bottom_sheet
        ) ?: return

        val behavior = BottomSheetBehavior.from(bottomSheet)
        val displayHeight = Resources.getSystem().displayMetrics.heightPixels
        val sheetHeight = (displayHeight * 1)
        bottomSheet.layoutParams.height = sheetHeight
        behavior.peekHeight = sheetHeight
        behavior.state = BottomSheetBehavior.STATE_EXPANDED
        behavior.isDraggable = true
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setUpToolBar()
        setUpObserver()
        viewModel.getPodcast(args.podcastId)

    }

    fun setUpObserver() {
        // Observador del detalle
        viewModel.uiState.observe(viewLifecycleOwner) { state ->
            val podcast = state.podcast ?: return@observe
            bindInfo(podcast)

            if (globalViewModel.uiState.value.currentPodcast?.id != podcast.id) {
                globalViewModel.prepareUIForPodcast()
            }
        }

        // Observador del estado global del reproductor
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                globalViewModel.uiState.collect { state ->
                    // Solo reflejar progreso si coincide con el podcast en detalle
                    if (state.currentPodcast?.id == currentDetailPodcast?.id) {
                        binding.apply {
                            playPause.icon = ContextCompat.getDrawable(
                                requireContext(),
                                if (state.isPlaying) R.drawable.ic_pause_f else R.drawable.ic_play
                            )
                            progressBar.progress = (state.progress * 100).toInt()
                            tvCurrentTime.text = state.currentPosition.toTimeString()
                            tvTotalTime.text = state.duration.toTimeString()
                        }
                    }
                }
            }
        }
    }


    private fun bindInfo(podcast: Podcast?) {
        podcast ?: return
        currentDetailPodcast = podcast
        localProgress = 0f
        localDuration = podcast.imageUrl?.length ?: 0 // si lo tienes o 0 si no
        updateProgressUI()

        binding.apply {
            tvTitle.text = podcast.title
            tvDescription.text = podcast.content
            tvAutor.text = podcast.authorName
            ivImage.loadUrl(podcast.imageUrl)
            tvDescription.post {
                binding.more.visibility =
                    if (binding.tvDescription.lineCount > 3) View.VISIBLE else View.GONE
            }
            var expanded = false
            binding.more.setOnClickListener {
                expanded = !expanded
                binding.tvDescription.maxLines = if (expanded) Int.MAX_VALUE else 4
                binding.more.text = getString(
                    if (expanded) R.string.ver_menos else R.string.ver_m_s
                )
            }
            playPause.setOnClickListener {
                podcast.let {
                    if (globalViewModel.uiState.value.currentPodcast?.id == it.id) {
                        globalViewModel.togglePlayPause()
                    } else {
                        globalViewModel.playPodcast(it)
                    }
                }
            }
            replay.setOnClickListener { globalViewModel.skipBackward() }
            forward.setOnClickListener { globalViewModel.skipForward() }
            progressBar()
        }
    }


    private fun progressBar() {
        binding.progressBar.apply {
            setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(
                    seekBar: SeekBar?,
                    progress: Int,
                    fromUser: Boolean
                ) {
                    if (fromUser) {
                        val newProgress = progress / 100f
                        globalViewModel.seekTo(newProgress)
                    }
                }

                override fun onStartTrackingTouch(seekBar: SeekBar?) {}
                override fun onStopTrackingTouch(seekBar: SeekBar?) {}
            })
        }
    }

    private fun updateProgressUI() {
        binding.apply {
            progressBar.progress = (localProgress * 100).toInt()
            tvCurrentTime.text = (localProgress * localDuration).toInt().toTimeString()
            tvTotalTime.text = localDuration.toTimeString()
        }
    }


    private fun setUpToolBar() {
        binding.toolbar.mainToolbar.apply {
            menu.clear()
            inflateMenu(R.menu.menu_podcast_play)

            setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.action_dowwnload -> {
                        Toast.makeText(requireContext(), "Descargando...", Toast.LENGTH_SHORT)
                            .show()
                        true
                    }

                    R.id.action_share -> {
                        Toast.makeText(requireContext(), "Compartir con...", Toast.LENGTH_SHORT)
                            .show()
                        true
                    }

                    else -> false
                }
            }
            navigationIcon = getDrawable(requireContext(), R.drawable.ic_arrow_down)
            setNavigationOnClickListener {
                val bottomSheet = dialog?.findViewById<FrameLayout>(
                    com.google.android.material.R.id.design_bottom_sheet
                )
                bottomSheet?.let {
                    val behavior = BottomSheetBehavior.from(it)
                    behavior.state = BottomSheetBehavior.STATE_HIDDEN
                }
            }
            title = ""
            logo = null
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}