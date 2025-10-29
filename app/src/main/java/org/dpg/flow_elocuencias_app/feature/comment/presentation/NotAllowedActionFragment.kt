package org.dpg.flow_elocuencias_app.feature.comment.presentation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.DialogFragment
import androidx.navigation.fragment.findNavController
import org.dpg.flow_elocuencias_app.R
import org.dpg.flow_elocuencias_app.databinding.FragmentActionNotAllowedBinding

class NotAllowedActionFragment : DialogFragment(R.layout.fragment_action_not_allowed) {
    private var _binding: FragmentActionNotAllowedBinding? = null
    private val binding get() = _binding!!

    override fun onStart() {
        super.onStart()

        dialog?.window?.setLayout(
            (resources.displayMetrics.widthPixels * 0.9).toInt(),
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
        dialog?.window?.setBackgroundDrawableResource(android.R.color.transparent)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_action_not_allowed, container, false)
        _binding = FragmentActionNotAllowedBinding.bind(view)
        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.apply {
            btnCancl.setOnClickListener {
                dismiss()
            }
            btnRedirect.setOnClickListener {
                navigateToStartFragment()
            }
        }
    }

    private fun navigateToStartFragment() {
        findNavController().navigate(NotAllowedActionFragmentDirections.actionNotAllowedActionFragmentToStart())
    }

}