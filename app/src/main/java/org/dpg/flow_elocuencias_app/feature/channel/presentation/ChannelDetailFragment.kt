package org.dpg.flow_elocuencias_app.feature.channel.presentation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.navigation.fragment.navArgs
import org.dpg.flow_elocuencias_app.databinding.FragmentChannelDetailBinding
import org.dpg.flow_elocuencias_app.feature.channel.domain.Channel
import org.koin.androidx.viewmodel.ext.android.viewModel

class ChannelDetailFragment() : Fragment() {

    private var _binding: FragmentChannelDetailBinding? = null
    private val binding get() = _binding!!

    private val args: ChannelDetailFragmentArgs by navArgs()
    private val viewmodel: ChannelDetailViewModel by viewModel()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentChannelDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setUpObserver()
        viewmodel.loadChannelDetail(args.channelId)
    }


    private fun setUpObserver() {
        val observer = Observer<ChannelDetailViewModel.UiState>() {
            if (it.isLoading) {
                //Loading
            }
            it.channel
        }
        viewmodel.uiState.observe(viewLifecycleOwner, observer)
    }

    private fun bindInfo(channel: Channel?) {
        binding.apply {

        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}