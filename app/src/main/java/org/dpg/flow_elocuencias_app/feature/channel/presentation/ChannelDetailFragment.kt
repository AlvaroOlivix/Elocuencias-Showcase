package org.dpg.flow_elocuencias_app.feature.channel.presentation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import org.dpg.flow_elocuencias_app.core.extension.loadUrl
import org.dpg.flow_elocuencias_app.databinding.FragmentChannelDetailBinding
import org.dpg.flow_elocuencias_app.feature.channel.domain.Channel
import org.dpg.flow_elocuencias_app.feature.channel.presentation.adapterPodcast.PodcastAdapterChannel
import org.koin.androidx.viewmodel.ext.android.viewModel

class ChannelDetailFragment() : Fragment() {

    private var _binding: FragmentChannelDetailBinding? = null
    private val binding get() = _binding!!

    private val args: ChannelDetailFragmentArgs by navArgs()
    private val viewmodel: ChannelDetailViewModel by viewModel()
    private lateinit var adapterC: PodcastAdapterChannel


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
        adapterC = PodcastAdapterChannel()
        setUpRecycler()
        setUpObserver()

        viewmodel.loadPodcasts(args.channelId)
    }


    private fun setUpObserver() {
        val observer = Observer<ChannelDetailViewModel.UiState>() {
            if (it.isLoading) {
                //Loading
            }
            bindInfo(it.channel)
            adapterC.submitList(it.podcasts)

        }
        viewmodel.uiState.observe(viewLifecycleOwner, observer)
    }

    private fun setUpRecycler() {
        binding.recyclerPodcasts.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = adapterC
        }
    }

    private fun bindInfo(channel: Channel?) {
        binding.apply {
            textChannelTitle.text = channel?.title
            textChannelLink.text = channel?.link
            imageChannelLogo.loadUrl(channel?.logoUrl)
            textChanneldescription.text = channel?.description
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}