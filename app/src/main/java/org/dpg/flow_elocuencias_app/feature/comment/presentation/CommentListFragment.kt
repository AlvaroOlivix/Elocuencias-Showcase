package org.dpg.flow_elocuencias_app.feature.comment.presentation

import android.content.res.Resources
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.lifecycle.Observer
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import org.dpg.flow_elocuencias_app.databinding.FragmentCommentsListBinding
import org.dpg.flow_elocuencias_app.feature.comment.presentation.commentsAdapter.CommentAdapter
import org.koin.androidx.viewmodel.ext.android.viewModel

class CommentListFragment : BottomSheetDialogFragment() {

    private var _binding: FragmentCommentsListBinding? = null
    private val binding get() = _binding!!

    private val viewModel: CommentListViewModel by viewModel()
    private lateinit var adapter: CommentAdapter
    private val args: CommentListFragmentArgs by navArgs()

    override fun onStart() {
        super.onStart()
        val bottomSheet = dialog?.findViewById<FrameLayout>(
            com.google.android.material.R.id.design_bottom_sheet
        ) ?: return
        val behavior = BottomSheetBehavior.from(bottomSheet)
        val displayHeight = Resources.getSystem().displayMetrics.heightPixels
        val sheetHeight = (displayHeight * 0.80).toInt()
        bottomSheet.layoutParams.height = sheetHeight
        behavior.peekHeight = sheetHeight
        behavior.state = BottomSheetBehavior.STATE_EXPANDED
        behavior.isDraggable = true
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentCommentsListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        adapter = CommentAdapter()
        setUpObserver()
        setUpRecycler()
        binding.apply {
            closeComments.setOnClickListener {
                dismiss()
            }
        }
        viewModel.getCommentList(args.podcastId)
    }


    private fun setUpObserver() {
        val observer = Observer<CommentListViewModel.UiState>() {
            if (it.isLoading) {
                //
            } else {
                adapter.submitList(it.comments)
            }
        }
        viewModel.uiState.observe(viewLifecycleOwner, observer)
    }

    private fun setUpRecycler() {
        binding.recyclerComments.adapter = adapter
        binding.recyclerComments.layoutManager = LinearLayoutManager(requireContext())


    }
}
