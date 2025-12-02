package org.dpg.flow_elocuencias_app.feature.channel.presentation

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.content.res.AppCompatResources.getDrawable
import androidx.core.net.toUri
import androidx.core.text.HtmlCompat
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import org.dpg.flow_elocuencias_app.R
import org.dpg.flow_elocuencias_app.core.extension.loadLogo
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
    ): View {
        _binding = FragmentChannelDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        adapterC = PodcastAdapterChannel {
            navigationToDetailPodcast(it.id)
        }
        requireActivity().onBackPressedDispatcher.addCallback(
            viewLifecycleOwner,
            object : OnBackPressedCallback(true) {
                override fun handleOnBackPressed() {
                    findNavController().navigateUp()
                }
            }
        )

        setUpRecycler()
        setUpObserver()
        viewmodel.loadPodcasts(args.channelId)
    }


    private fun setUpObserver() {
        val observer = Observer<ChannelDetailViewModel.UiState> { uiState ->
            bindInfo(uiState.channel)

            if (uiState.podcasts.isEmpty()) {
                binding.recyclerPodcasts.isVisible = false
                binding.tvNoPodcasts.isVisible = true
            } else {
                binding.recyclerPodcasts.isVisible = true
                binding.tvNoPodcasts.isVisible = false
                adapterC.submitList(uiState.podcasts.reversed())
            }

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
            imageChannelLogo.loadLogo(channel?.logoUrl)
            textChanneldescription.text =
                HtmlCompat.fromHtml(channel?.description ?: " ", HtmlCompat.FROM_HTML_MODE_LEGACY)
            binding.topBar.mainToolbar.apply {
                setNavigationOnClickListener { findNavController().navigateUp() }
                navigationIcon = getDrawable(requireContext(), R.drawable.ic_arrow_back)
                title = ""
                logo = null
                menu.clear()
                inflateMenu(R.menu.menu_channel_detail)
                setOnMenuItemClickListener { menuItem ->
                    when (menuItem.itemId) {
                        R.id.action_web -> {
                            channel?.link?.let { url ->
                                val intent = Intent(Intent.ACTION_VIEW, url.toUri())
                                context.startActivity(intent)
                            }
                            true
                        }

                        else -> false
                    }
                }
            }
        }
    }

    private fun navigationToDetailPodcast(podcastId: Int) {
        findNavController().navigate(
            ChannelDetailFragmentDirections.actionFragmentChannelDetailToFragmentChannelDetail(
                podcastId
            )
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}