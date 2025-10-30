package org.dpg.flow_elocuencias_app.feature.comment.presentation

import android.content.res.Resources
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.Toast
import androidx.lifecycle.Observer
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import org.dpg.flow_elocuencias_app.databinding.FragmentCommentsListBinding
import org.dpg.flow_elocuencias_app.feature.comment.data.remote.NewComment
import org.dpg.flow_elocuencias_app.feature.comment.presentation.commentsAdapter.CommentAdapter
import org.dpg.flow_elocuencias_app.feature.user.data.UserLocalManage
import org.koin.androidx.viewmodel.ext.android.viewModel

class CommentListFragment : BottomSheetDialogFragment() {

    private var _binding: FragmentCommentsListBinding? = null
    private val binding get() = _binding!!

    private val viewModel: CommentListViewModel by viewModel()
    private lateinit var adapterC: CommentAdapter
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
        adapterC = CommentAdapter()
        setUpObserver()
        setUpRecycler()

        binding.apply {
            closeComments.setOnClickListener { dismiss() }

            val userLocalManage = UserLocalManage(requireContext())

            if (!userLocalManage.isLoggedIn()) {
                editTextComment.apply {
                    hint = "Inicia sesión para comentar"
                    isFocusable = false
                    isFocusableInTouchMode = false
                    isCursorVisible = false
                    isClickable = true
                    setOnClickListener {
                        navigateToNotAllowed()
                    }
                }
            } else {
                editTextComment.apply {
                    isFocusable = true
                    isFocusableInTouchMode = true
                    isCursorVisible = true
                    isClickable = true
                }
            }

            sendButton.setOnClickListener {
                if (!userLocalManage.isLoggedIn()) {
                    Toast.makeText(requireContext(), "Debes iniciar sesión", Toast.LENGTH_SHORT)
                        .show()
                    return@setOnClickListener
                }

                val content = editTextComment.text.toString().trim()
                if (content.isNotEmpty()) {
                    val newComment = NewComment(
                        podcastId = args.podcastId,
                        content = content
                    )
                    viewModel.sendComment(newComment)
                    editTextComment.setText("")
                }
            }
        }

        viewModel.getCommentList(args.podcastId)
    }


    private fun setUpObserver() {
        val observer = Observer<CommentListViewModel.UiState> { state ->
            if (state.isLoading) {
                // mostrar loading
            } else {
                Log.d("CommentsObserver", "comments: ${state.comments}")

                adapterC.submitList(state.comments.toList())
            }
        }
        viewModel.uiState.observe(viewLifecycleOwner, observer)
    }

    private fun setUpRecycler() {
        binding.recyclerComments.apply {
            adapter = adapterC
            layoutManager = LinearLayoutManager(requireContext())
        }
    }

    private fun navigateToNotAllowed() {
        findNavController().navigate(CommentListFragmentDirections.actionCommentListFragmentToNotAllowedActionFragment())
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
