package org.dpg.flow_elocuencias_app.feature.user.presentation

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import org.dpg.flow_elocuencias_app.R
import org.dpg.flow_elocuencias_app.databinding.FragmentStartBinding
import androidx.core.content.edit

class StartFragment() : Fragment(R.layout.fragment_start) {

    //Binding
    private var _binding: FragmentStartBinding? = null
    private val binding get() = _binding!!


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentStartBinding.inflate(inflater, container, false)
        val view = binding.root
        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bindInfo()
    }

    fun bindInfo() {
        binding.apply {
            btnSkip.setOnClickListener {
                navigateToPodcast()
                saveGuestMode(true)
            }
            btnLogin.setOnClickListener {
                navigateToLogIn()
            }
        }
    }
    private fun saveGuestMode(isGuest: Boolean) {
        val prefs = requireContext().getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
        prefs.edit { putBoolean("isGuest", isGuest) }
    }

    fun navigateToPodcast() {
        findNavController().navigate(R.id.action_startFragment_to_podcastFragment)
    }

    fun navigateToLogIn() {
        findNavController().navigate(R.id.action_startFragment_to_loginFragment)
    }

}