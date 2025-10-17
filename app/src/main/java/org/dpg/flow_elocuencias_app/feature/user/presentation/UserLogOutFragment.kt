package org.dpg.flow_elocuencias_app.feature.user.presentation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import androidx.navigation.fragment.findNavController
import org.dpg.flow_elocuencias_app.R
import org.dpg.flow_elocuencias_app.databinding.FragmentUserLogOutBinding
import org.dpg.flow_elocuencias_app.feature.user.data.UserLocalManage

class UserLogOutFragment : DialogFragment(R.layout.fragment_user_log_out) {

    private var _binding: FragmentUserLogOutBinding? = null
    private val binding get() = _binding!!
    private lateinit var userPrefs: UserLocalManage


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_user_log_out, container, false)
        _binding = FragmentUserLogOutBinding.bind(view)
        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        userPrefs = UserLocalManage(requireContext())
        binding.apply {
            btnCancel.setOnClickListener {
                dismiss()
            }
            btnLogOut.setOnClickListener {
                logOut()
            }
        }
    }

    override fun onStart() {
        super.onStart()

        dialog?.window?.setLayout(
            (resources.displayMetrics.widthPixels * 0.9).toInt(),
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
        dialog?.window?.setBackgroundDrawableResource(android.R.color.transparent)
    }
    private fun logOut() {
        Toast.makeText(requireContext(), "Has cerrado sesión", Toast.LENGTH_SHORT).show()
        userPrefs.clear()
        findNavController().navigate(R.id.action_logOutFragment_to_startFragment)
    }
}