package org.dpg.flow_elocuencias_app.feature.channel.presentation

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import androidx.core.view.isVisible
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.gms.ads.AdRequest
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.search.SearchView
import org.dpg.flow_elocuencias_app.R
import org.dpg.flow_elocuencias_app.core.extension.setupTopBarWithBottomNav
import org.dpg.flow_elocuencias_app.databinding.ChannelsFragmentBinding
import org.dpg.flow_elocuencias_app.feature.channel.presentation.adapter.ChannelAdapter
import org.koin.androidx.viewmodel.ext.android.viewModel

class ChannelFragmentList : Fragment() {

    private var _binding: ChannelsFragmentBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ChannelListViewModel by viewModel()
    private lateinit var adapterCh: ChannelAdapter
    private lateinit var searchChannelAdapter: ChannelAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        _binding = ChannelsFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapterCh = ChannelAdapter { navigationToDetail(it.id) }
        searchChannelAdapter = ChannelAdapter { navigationToDetail(it.id) }

        setUpRecycler()
        setUpToolbar()
        setUpObserver()
        setupSearch()

        binding.apply {
            swipeRefresh.setOnRefreshListener { viewModel.loadChannels() }
            searchBar.setOnClickListener { searchView.show() }
            feedBackLoading.isVisible = true
            rvChannels.isVisible = false
                val adRequest = AdRequest.Builder().build()
                publi3.loadAd(adRequest)
        }

        viewModel.loadChannels()
    }

    private fun setUpRecycler() {
        binding.rvChannels.layoutManager = LinearLayoutManager(requireContext())
        binding.rvChannels.adapter = adapterCh

        binding.recyclerViewSearchChannels.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerViewSearchChannels.adapter = searchChannelAdapter
    }

    private fun setUpObserver() {
        viewModel.uiState.observe(viewLifecycleOwner) { uiState ->
            val hasChannels = uiState.channels.isNotEmpty()

            binding.feedBackLoading.isVisible = !hasChannels && !uiState.isLoading
            binding.rvChannels.isVisible = hasChannels

            adapterCh.submitList(uiState.channels.toList())

            binding.swipeRefresh.isRefreshing = uiState.isLoading && !hasChannels
        }
        viewModel.searchResults.observe(viewLifecycleOwner) { results ->
            searchChannelAdapter.submitList(results)
            binding.recyclerViewSearchChannels.isVisible = results.isNotEmpty()
        }


    }

    private fun setUpToolbar() {
        binding.topBar.mainToolbar.apply {
            title = "CANALES"
            logo = null
            val bottomNav = requireActivity().findViewById<BottomNavigationView>(R.id.bottom_nav)
            setupTopBarWithBottomNav(bottomNav)
        }

    }

    private fun setupSearch() {
        val bottomNav = requireActivity().findViewById<BottomNavigationView>(R.id.bottom_nav)

        binding.searchBar.setOnClickListener { binding.searchView.show() }

        binding.searchView.apply {
            addTransitionListener { _, _, newState ->
                bottomNav.visibility = if (newState == SearchView.TransitionState.SHOWN) View.GONE else View.VISIBLE
            }

            editText.addTextChangedListener { editable ->
                val query = editable?.toString()?.trim() ?: ""
                viewModel.search(query)
            }

            editText.setOnEditorActionListener { v, actionId, _ ->
                if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                    val imm = context.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
                    imm.hideSoftInputFromWindow(v.windowToken, 0)
                    v.clearFocus()
                    binding.recyclerViewSearchChannels.layoutParams.height = ViewGroup.LayoutParams.MATCH_PARENT
                    binding.recyclerViewSearchChannels.requestLayout()
                    true
                } else false
            }
        }
    }

    private fun navigationToDetail(channelId: Int) {
        findNavController().navigate(
            ChannelFragmentListDirections.actionFragmentChannelListToFragmentChannelDetail(channelId)
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}