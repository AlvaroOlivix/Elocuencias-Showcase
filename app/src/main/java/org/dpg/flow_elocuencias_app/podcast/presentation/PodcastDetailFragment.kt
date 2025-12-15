package org.dpg.flow_elocuencias_app.podcast.presentation

import android.content.Intent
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
import androidx.core.text.HtmlCompat
import androidx.core.view.isVisible
import androidx.core.widget.NestedScrollView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.google.android.gms.ads.AdRequest
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener
import kotlinx.coroutines.launch
import org.dpg.flow_elocuencias_app.R
import org.dpg.flow_elocuencias_app.core.extension.extractYouTubeId
import org.dpg.flow_elocuencias_app.core.extension.loadLogo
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
    private var youTubePlayer: YouTubePlayer? = null
    private var localProgress = 0f
    private var localDuration = 0

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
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
        bottomSheet.layoutParams.height = displayHeight
        behavior.peekHeight = displayHeight
        behavior.state = BottomSheetBehavior.STATE_EXPANDED
        behavior.isDraggable = true
        val scrollView = view?.findViewById<NestedScrollView>(R.id.scrollView)
        scrollView?.setOnScrollChangeListener { _, _, scrollY, _, _ ->
            behavior.isDraggable = scrollY == 0
        }
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setUpToolBar()
        binding.skeleton.skeletonLayout.apply {
            maskCornerRadius = 24f
            showShimmer = true
            shimmerDurationInMillis = 1000
            showSkeleton()
        }
        binding.scrollView.isVisible = false
        setUpObserver()

        binding.apply {
            commentBtn.setOnClickListener {
                navigationComments(args.podcastId)
            }
            commentsInput.setOnClickListener {
                navigationComments(args.podcastId)
            }
            val adRequest = AdRequest.Builder().build()
            publi.loadAd(adRequest)
        }
        viewModel.getPodcast(args.podcastId)
    }

    private fun setUpObserver() {
        viewModel.uiState.observe(viewLifecycleOwner) { state ->
            when {
                state.isLoading -> {
                    binding.skeleton.skeletonLayout.showSkeleton()
                    binding.scrollView.isVisible = false
                }

                state.podcast != null -> {
                    binding.skeleton.skeletonLayout.showOriginal()
                    binding.scrollView.isVisible = true
                    bindInfo(state.podcast)
                    binding.commentsNmb.text = state.commentCount.toString()
                    if (globalViewModel.uiState.value.currentPodcast?.id != state.podcast.id) {
                        globalViewModel.prepareUIForPodcast()
                    }
                }

                else -> {
                    binding.skeleton.skeletonLayout.showOriginal()
                    binding.scrollView.isVisible = true
                }
            }
        }
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                globalViewModel.uiState.collect { state ->
                    val podcast = currentDetailPodcast ?: return@collect
                    if (state.currentPodcast?.id == podcast.id || (state.showingVideo && state.videoUrl == podcast.mediaUrl)) {
                        binding.apply {
                            playPause.icon = ContextCompat.getDrawable(
                                requireContext(),
                                if (state.isPlaying) R.drawable.ic_pause_f else R.drawable.ic_play
                            )
                            progressBar.progress = (state.progress * 100).toInt()
                            tvCurrentTime.text = state.currentPosition.toTimeString()
                            tvTotalTime.text = state.duration.toTimeString()
                            if (state.showingVideo && state.videoUrl != null) {
                                showYoutubeVideo(state.videoUrl)
                            } else {
                                hideYoutubeVideo()
                            }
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
        localDuration = podcast.imageUrl?.length ?: 0
        updateProgressUI()

        binding.apply {
            tvTitle.text = podcast.title
            tvDescription.text = HtmlCompat.fromHtml(podcast.content, HtmlCompat.FROM_HTML_MODE_LEGACY)
            ivImage.loadLogo(podcast.imageUrl)
            tvDescription.post {
                more.visibility = if (tvDescription.lineCount > 3) View.VISIBLE else View.GONE
            }
            var expanded = false
            more.setOnClickListener {
                expanded = !expanded
                tvDescription.maxLines = if (expanded) Int.MAX_VALUE else 4
                more.text = getString(if (expanded) R.string.ver_menos else R.string.ver_m_s)
            }
            playPause.setOnClickListener {
                podcast.let {
                    val audioUrl = it.audioUrl
                    if (audioUrl.isNullOrEmpty()) {
                        Toast.makeText(requireContext(), "Audio no disponible", Toast.LENGTH_SHORT).show()
                    } else {
                        if (globalViewModel.uiState.value.currentPodcast?.id == it.id) {
                            globalViewModel.togglePlayPause()
                        } else {
                            globalViewModel.playPodcast(it)
                        }
                    }
                }
            }

            replay.setOnClickListener { globalViewModel.skipBackward() }
            forward.setOnClickListener { globalViewModel.skipForward() }
            progressBar()

            if (!podcast.mediaUrl.isNullOrEmpty()) {
                cardYoutube.visibility = View.VISIBLE
                cardYoutube.setOnClickListener {
                    val podcastUrl = podcast.mediaUrl
                    if (youtubePlayerView.isVisible) {
                        hideYoutubeVideo()
                        globalViewModel.toggleVideo(podcast)
                        videoYoutube.setIconResource(R.drawable.ic_play_o)
                        change.text = getString(R.string.change_video)
                    } else {
                        showYoutubeVideo(podcastUrl)
                        globalViewModel.toggleVideo(podcast)

                        videoYoutube.setIconResource(R.drawable.ic_music)
                        change.text = getString(R.string.change_audio)
                    }
                }
            } else {
                cardYoutube.visibility = View.GONE
            }

        }
    }

    private fun progressBar() {
        binding.progressBar.apply {
            setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(
                    seekBar: SeekBar?, progress: Int, fromUser: Boolean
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


    private fun showYoutubeVideo(videoUrl: String) {
        val videoId = videoUrl.extractYouTubeId() ?: return
        binding.youtubePlayerView.visibility = View.VISIBLE
        binding.ivImage.visibility = View.GONE

        if (youTubePlayer == null) {
            binding.youtubePlayerView.enableAutomaticInitialization = false
            binding.youtubePlayerView.initialize(object : AbstractYouTubePlayerListener() {
                override fun onReady(youTubePlayer: YouTubePlayer) {
                    this@PodcastDetailFragment.youTubePlayer = youTubePlayer
                    this@PodcastDetailFragment.youTubePlayer?.cueVideo(videoId, 0f)
                }
            })
        } else {
            youTubePlayer?.cueVideo(videoId, 0f)
        }
    }

    private fun hideYoutubeVideo() {
        youTubePlayer?.pause()
        binding.youtubePlayerView.visibility = View.GONE
        binding.ivImage.visibility = View.VISIBLE
    }


    private fun setUpToolBar() {
        binding.toolbar.mainToolbar.apply {
            menu.clear()
            inflateMenu(R.menu.menu_podcast_play)

            setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.action_dowwnload -> {
                        Toast.makeText(requireContext(), "Descargando...", Toast.LENGTH_SHORT).show()
                        true
                    }

                    R.id.action_share -> {
                        currentDetailPodcast?.link?.let { url ->
                            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(Intent.EXTRA_SUBJECT, currentDetailPodcast?.title)
                                putExtra(Intent.EXTRA_TEXT, url)
                            }
                            val chooser = Intent.createChooser(shareIntent, "Compartir podcast")
                            startActivity(chooser)
                        } ?: run {
                            Toast.makeText(requireContext(), "No hay enlace para compartir", Toast.LENGTH_SHORT).show()
                        }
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

    private fun navigationComments(podcastId: Int) {
        findNavController().navigate(
            PodcastDetailFragmentDirections.actionFragmentPodcastDetailToCommentListFragment(
                podcastId
            )
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding.youtubePlayerView.release()
        _binding = null
    }
}