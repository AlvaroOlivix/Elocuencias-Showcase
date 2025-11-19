package org.dpg.flow_elocuencias_app.podcast.presentation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.gms.ads.AdRequest
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.tabs.TabLayout
import org.dpg.flow_elocuencias_app.R
import org.dpg.flow_elocuencias_app.core.extension.setupTopBarWithBottomNav
import org.dpg.flow_elocuencias_app.databinding.PodcastFragmentBinding
import org.dpg.flow_elocuencias_app.feature.category.presetation.CategoryAdapter
import org.dpg.flow_elocuencias_app.podcast.domain.Podcast
import org.dpg.flow_elocuencias_app.podcast.presentation.adapter.PodcastAdapter
import org.koin.androidx.viewmodel.ext.android.viewModel

class PodcastFragmentList : Fragment() {
    private var _binding: PodcastFragmentBinding? = null
    private val binding get() = _binding!!

    private val viewModel: PodcastListViewModel by viewModel()
    private lateinit var podcastAdapter: PodcastAdapter
    private lateinit var categoriesAdapter: CategoryAdapter
    private var lastList: List<Podcast>? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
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
        categoriesAdapter = CategoryAdapter {
            navigateToSearchFiltered(it.name)
        }
        setUpObserver()
        setUpRecycler()
        setUpTopBar()
        setupTabs()
        setUpSearch()
        binding.apply {
            val adRequest = AdRequest.Builder().build()
            publi1.loadAd(adRequest)
        }
        viewModel.loadRecents()
    }


    private fun setUpRecycler() {
        binding.recyclerViewPodcast.apply {
            layoutManager =
                LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
            adapter = podcastAdapter
        }
        binding.recyclerViewCats.apply {
            layoutManager = GridLayoutManager(requireContext(), 2)
            adapter = categoriesAdapter
        }
    }

    private fun setUpObserver() {
        val observer = Observer<PodcastListViewModel.UiState>() { uiState ->
            binding.loadingIndicator.isVisible = uiState.isLoading
            val newList = uiState.podcasts
            if (newList.isNotEmpty() && newList != lastList) {
                lastList = newList
                podcastAdapter.submitList(newList.toList()) {
                    binding.recyclerViewPodcast.scrollToPosition(0)
                }
            }
            categoriesAdapter.submitList(uiState.categories)
        }
        viewModel.uiState.observe(viewLifecycleOwner, observer)
    }

    private fun setupTabs() {
        binding.tab.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                when (tab.position) {
                    0 -> { // RECIENTES
                        binding.apply {
                            viewModel.loadRecents()
                            recyclerViewCats.visibility = View.GONE
                            recyclerViewPodcast.visibility = View.VISIBLE
                        }
                    }

                    1 -> { // Recomendados
                        binding.apply {
                            viewModel.loadRecommended()
                            recyclerViewCats.visibility = View.GONE
                            recyclerViewPodcast.visibility = View.VISIBLE
                        }
                    }

                    2 -> { // Categorias
                        binding.apply {
                            viewModel.loadCategories()
                            recyclerViewCats.visibility = View.VISIBLE
                            recyclerViewPodcast.visibility = View.GONE
                        }
                    }
                }
            }

            override fun onTabUnselected(tab: TabLayout.Tab) {}
            override fun onTabReselected(tab: TabLayout.Tab) {}
        })
    }

    private fun setUpTopBar() {
        binding.topBar.mainToolbar.apply {
            setNavigationOnClickListener {
                Toast.makeText(requireContext(), "Configuración", Toast.LENGTH_SHORT).show()
            }
            val bottomNav = requireActivity().findViewById<BottomNavigationView>(R.id.bottom_nav)
            setupTopBarWithBottomNav(bottomNav)
        }
    }

    private fun setUpSearch() {
        binding.searchBar.setOnClickListener { navigateToSearchFragment() }
    }

    private fun navigateToPodcastDetail(podcastId: Int) {
        findNavController().navigate(
            PodcastFragmentListDirections.actionFragmentPodcastListToFragmentPodcastDetail(podcastId)
        )
    }

    private fun navigateToSearchFragment() {
        findNavController().navigate(R.id.action_fragmentPodcastList_to_searchFragment)
    }

    private fun navigateToSearchFiltered(categoryName: String) {
        findNavController().navigate(
            PodcastFragmentListDirections.actionFragmentPodcastListToSearchFragment(categoryName)
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}