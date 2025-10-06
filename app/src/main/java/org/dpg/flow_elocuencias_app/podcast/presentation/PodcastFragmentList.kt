package org.dpg.flow_elocuencias_app.podcast.presentation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import org.dpg.flow_elocuencias_app.databinding.PodcastFragmentBinding
import org.dpg.flow_elocuencias_app.podcast.presentation.adapter.PodcastAdapter
import org.koin.androidx.viewmodel.ext.android.viewModel

class PodcastFragmentList : Fragment() {
    private var _binding: PodcastFragmentBinding? = null
    private val binding get() = _binding!!

    private val viewModel: PodcastListViewModel by viewModel()
    private lateinit var podcastAdapter: PodcastAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = PodcastFragmentBinding.inflate(inflater, container, false)
        val view = binding.root
        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        podcastAdapter = PodcastAdapter { podcast ->
            navigateToPodcastDetail(podcast.id)
        }
        setUpObserver()
        setUpRecycler()
        setUpTopBar()

        viewModel.loadPodcasts()
    }

    private fun setUpRecycler() {
        binding.recyclerViewPodcast.apply {
            layoutManager =
                LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
            adapter = podcastAdapter
        }
    }

    private fun setUpObserver() {
        val observer = Observer<PodcastListViewModel.UiState>() { uiState ->
            uiState.podcasts.let {
                podcastAdapter.submitList(it)
            }
            if (uiState.isLoading) {
                binding.loadingIndicator.visibility = View.VISIBLE
            } else {
                binding.loadingIndicator.visibility = View.GONE
            }
        }
        viewModel.uiState.observe(viewLifecycleOwner, observer)
    }

    private fun setUpTopBar() {
        binding.apply {
            searchBar.setOnClickListener {
                searchView.show()
            }
        }
    }

    private fun navigateToPodcastDetail(podcastId: Int) {
        findNavController().navigate(
            PodcastFragmentListDirections.actionFragmentPodcastListToFragmentPodcastDetail(
                podcastId
            )
        )
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}