package org.dpg.flow_elocuencias_app.podcast.presentation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import org.dpg.flow_elocuencias_app.R
import org.dpg.flow_elocuencias_app.core.extension.loadUrl
import org.dpg.flow_elocuencias_app.databinding.FragmentPodcastDetailBinding
import org.dpg.flow_elocuencias_app.podcast.domain.Podcast
import org.koin.androidx.viewmodel.ext.android.viewModel


class PodcastDetailFragment : Fragment() {

    private var _binding: FragmentPodcastDetailBinding? = null
    private val binding get() = _binding!!
    private val viewModel: PodcastDetailViewModel by viewModel()
    private val args: PodcastDetailFragmentArgs by navArgs()


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentPodcastDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setUpObserver()
        setUpTopBar()
        viewModel.getPodcast(args.podcastId)
    }

    fun setUpObserver() {
        val observer = Observer<PodcastDetailViewModel.UiState> {
            bindInfo(it.podcast)
        }
        viewModel.uiState.observe(viewLifecycleOwner, observer)
    }


    fun bindInfo(podcast: Podcast?) {
        binding.apply {
            tvId.text = podcast?.id.toString()
            tvTitle.text = podcast?.title
            tvAuthor.text = podcast?.authorName
            tvCoAuthors.text = podcast?.coAuthors?.joinToString(", ")
            tvPublishDate.text = podcast?.publishDate
            tvDescription.text = podcast?.description
            ivImage.loadUrl(podcast?.imageUrl)
            tvAudioUrl.text = podcast?.audioUrl
        }
    }

    fun setUpTopBar() {
        binding.topBar.apply {
            mainToolbar.title = "Podcast"
            mainToolbar.setNavigationIcon(R.drawable.ic_arrow_back)
            mainToolbar.setNavigationOnClickListener {
                findNavController().navigateUp()
            }
        }
    }
}