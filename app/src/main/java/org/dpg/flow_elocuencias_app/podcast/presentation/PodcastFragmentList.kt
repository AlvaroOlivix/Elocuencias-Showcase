package org.dpg.flow_elocuencias_app.podcast.presentation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.tabs.TabLayout
import org.dpg.flow_elocuencias_app.categoria.presetation.CategoryAdapter
import org.dpg.flow_elocuencias_app.databinding.PodcastFragmentBinding
import org.dpg.flow_elocuencias_app.podcast.presentation.adapter.PodcastAdapter
import org.koin.androidx.viewmodel.ext.android.viewModel

class PodcastFragmentList : Fragment() {
    private var _binding: PodcastFragmentBinding? = null
    private val binding get() = _binding!!

    private val viewModel: PodcastListViewModel by viewModel()
    private lateinit var podcastAdapter: PodcastAdapter
    private lateinit var categoriesAdapter: CategoryAdapter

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
        categoriesAdapter = CategoryAdapter { category ->
            Toast.makeText(requireContext(), "Categoría seleccionada: ${category.name}", Toast.LENGTH_SHORT).show()
            //filterPodcastsByCategory(category.id)
        }

        setUpObserver()
        setUpRecycler()
        setUpTopBar()
        setupTabs()
        viewModel.loadCategories()
        viewModel.loadPodcasts()
    }

    private fun setUpRecycler() {
        binding.recyclerViewPodcast.apply {
            layoutManager =
                LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
            adapter = podcastAdapter
        }
        binding.recyclerViewCats.apply {
            layoutManager =
                GridLayoutManager(requireContext(), 2)
            adapter = categoriesAdapter
        }
    }

    private fun setUpObserver() {
        val observer = Observer<PodcastListViewModel.UiState>() { uiState ->
            podcastAdapter.submitList(uiState.podcasts)
            categoriesAdapter.submitList(uiState.categories)

            if (uiState.isLoading) {
                binding.loadingIndicator.visibility = View.VISIBLE
            } else {
                binding.loadingIndicator.visibility = View.GONE
            }
        }
        viewModel.uiState.observe(viewLifecycleOwner, observer)
    }

    private fun setupTabs() {
        binding.tab.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                when (tab.position) {
                    0 -> { // Categorías
                        binding.recyclerViewCats.visibility = View.VISIBLE
                        binding.recyclerViewPodcast.visibility = View.GONE
                    }
                    1 -> { // Recientes
                        binding.recyclerViewCats.visibility = View.GONE
                        binding.recyclerViewPodcast.visibility = View.VISIBLE
                    }
                    2 -> { // Recomendados
                        binding.recyclerViewCats.visibility = View.GONE
                        binding.recyclerViewPodcast.visibility = View.VISIBLE
                        // viewModel.loadRecommendedPodcasts()
                    }
                }
            }

            override fun onTabUnselected(tab: TabLayout.Tab) {}
            override fun onTabReselected(tab: TabLayout.Tab) {}
        })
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