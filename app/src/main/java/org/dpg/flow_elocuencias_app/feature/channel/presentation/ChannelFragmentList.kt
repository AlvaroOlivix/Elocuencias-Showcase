package org.dpg.flow_elocuencias_app.feature.channel.presentation

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.GridLayoutManager
import org.dpg.flow_elocuencias_app.R
import org.dpg.flow_elocuencias_app.feature.channel.presentation.adapter.ChannelAdapter
import org.dpg.flow_elocuencias_app.databinding.ChannelsFragmentBinding
import org.koin.androidx.viewmodel.ext.android.viewModel

class ChannelFragmentList() : Fragment() {

    private var _binding: ChannelsFragmentBinding? = null
    private val binding get() = _binding!!
    private val viewModel: ChannelListViewModel by viewModel()
    private lateinit var adapter: ChannelAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = ChannelsFragmentBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        adapter = ChannelAdapter{
            navigationToDetail(it.id)
        }
        stUpRecycler()
        setUpToolbar()
        setUpObserver()
        viewModel.loadChannels()
    }

    fun stUpRecycler() {
        binding.rvChannels.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.rvChannels.adapter = adapter
    }

    fun setUpObserver() {
        val observer = Observer<ChannelListViewModel.UiState> { uiState ->
            uiState.channels.let { adapter.submitList(it) }
            Log.d("ChannelV", "Adapter submitted ${uiState.channels.size} channels")
        }
        viewModel.uiState.observe(viewLifecycleOwner, observer)
    }

    fun setUpToolbar() {
        binding.topBar.mainToolbar.apply {
            title = "CANALES"
            logo = null
            setNavigationIcon(R.drawable.ic_home)
        }
    }

    fun navigationToDetail(channelId: Int) {
        findNavController().navigate(
            ChannelFragmentListDirections.actionFragmentChannelListToFragmentChannelDetail(
                channelId
            )
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}