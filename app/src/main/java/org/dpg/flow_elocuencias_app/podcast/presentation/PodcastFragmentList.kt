package org.dpg.flow_elocuencias_app.podcast.presentation

import android.content.res.Configuration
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
import org.dpg.flow_elocuencias_app.R
import org.dpg.flow_elocuencias_app.feature.category.presetation.CategoryAdapter
import org.dpg.flow_elocuencias_app.databinding.PodcastFragmentBinding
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
            Toast.makeText(
                requireContext(),
                "Categoría seleccionada: ${category.name}",
                Toast.LENGTH_SHORT
            ).show()
            //filterPodcastsByCategory(category.id)
        }
        setUpObserver()
        setUpRecycler()
        setUpTopBar()
        setupTabs()
        setUpSearch()
        updateLogo()
        viewModel.loadRecents()
    }
    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
        updateLogo()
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
            if (uiState.isLoading) {
                binding.loadingIndicator.visibility = View.VISIBLE
            } else {
                binding.loadingIndicator.visibility = View.GONE
            }
            if (uiState.podcasts != lastList) {
                lastList = uiState.podcasts
                podcastAdapter.submitList(uiState.podcasts.toList()) {
                    binding.recyclerViewPodcast.post {
                        binding.recyclerViewPodcast.scrollToPosition(0)
                    }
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
        }
    }

    fun setUpSearch() {
        binding.searchBar.setOnClickListener {
            navigateToSearchFragment()
        }
    }

    private fun navigateToPodcastDetail(podcastId: Int) {
        findNavController().navigate(
            PodcastFragmentListDirections.actionFragmentPodcastListToFragmentPodcastDetail(
                podcastId
            )
        )
    }

    private fun navigateToSearchFragment() {
        findNavController().navigate(R.id.action_fragmentPodcastList_to_searchFragment)

    }
    private fun updateLogo() {
        val nightModeFlags = resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK
        val isDarkMode = nightModeFlags == Configuration.UI_MODE_NIGHT_YES
        binding.topBar.mainToolbar.setLogo(
            if(isDarkMode) R.drawable.logo_xl_lum_notint else R.drawable.logo_xl_dark_new_size
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}