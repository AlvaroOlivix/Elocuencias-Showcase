package org.dpg.flow_elocuencias_app.podcast.presentation.ui

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.navigation.findNavController
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.search.SearchView
import org.dpg.flow_elocuencias_app.databinding.FragmentSearchBinding
import org.dpg.flow_elocuencias_app.podcast.presentation.adapterSearch.SearchAdapter
import org.koin.androidx.viewmodel.ext.android.viewModel

class SearchFragment : Fragment() {
    private var _binding: FragmentSearchBinding? = null
    private val binding get() = _binding!!
    private val viewmodel: SearchViewModel by viewModel()
    private lateinit var adapterS: SearchAdapter

    private val args: SearchFragmentArgs by navArgs()


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentSearchBinding.inflate(inflater, container, false)
        val view = binding.root
        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapterS = SearchAdapter {
            navigateToDetail(it.id)
        }
        setUpObserver()
        setUpRecycler()
        binding.apply {
            searchView.show()
        }
        val categoryName = args.categoryName

        if (categoryName.isNotEmpty()) {
            viewmodel.search(categoryName)
            binding.searchView.editText.setText(categoryName)
            binding.searchView.editText.hint = "Buscar podcast..."
            binding.searchView.editText.clearFocus()
        }
        setupSearch()

    }

    private fun setUpObserver() {
        val observer = Observer<SearchViewModel.UiState>() {
            if (it.isLoading) {
                //
            }
            adapterS.submitList(it.podcasts)
        }
        viewmodel.uiState.observe(viewLifecycleOwner, observer)
    }

    private fun setUpRecycler() {
        binding.recyclerViewSearch.apply {
            adapter = adapterS
            layoutManager = LinearLayoutManager(requireContext())
        }
    }

    private fun setupSearch() {
        binding.searchView.apply {

            addTransitionListener { _, _, newState ->
                if (newState == SearchView.TransitionState.HIDDEN) {
                    val imm =
                        context.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
                    imm.hideSoftInputFromWindow(editText.windowToken, 0)
                    findNavController().popBackStack()
                }
            }
            editText.addTextChangedListener { editable ->
                val query = editable?.toString()?.trim() ?: ""
                viewmodel.search(query)
            }
            editText.setOnEditorActionListener { v, actionId, _ ->
                if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                    val imm =
                        context.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
                    imm.hideSoftInputFromWindow(v.windowToken, 0)
                    v.clearFocus()
                    binding.recyclerViewSearch.layoutParams.height =
                        ViewGroup.LayoutParams.MATCH_PARENT
                    binding.recyclerViewSearch.requestLayout()
                    true
                } else false
            }
        }
    }

    private fun navigateToDetail(podcastId: Int) {
        findNavController().navigate(
            SearchFragmentDirections.actionSearchFragmentToFragmentPodcastDetail(
                podcastId
            )
        )
    }
}