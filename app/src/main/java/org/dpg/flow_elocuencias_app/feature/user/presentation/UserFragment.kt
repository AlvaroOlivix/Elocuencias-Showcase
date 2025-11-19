package org.dpg.flow_elocuencias_app.feature.user.presentation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.google.android.material.bottomnavigation.BottomNavigationView
import org.dpg.flow_elocuencias_app.R
import org.dpg.flow_elocuencias_app.core.extension.setupTopBarWithBottomNav
import org.dpg.flow_elocuencias_app.databinding.FragmentUserBinding
import org.dpg.flow_elocuencias_app.feature.user.data.UserLocalManage

class UserFragment() : Fragment(R.layout.fragment_user) {

    private var _binding: FragmentUserBinding? = null
    private val binding get() = _binding!!
    private lateinit var userPrefs: UserLocalManage


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentUserBinding.inflate(inflater, container, false)
        val view = binding.root
        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        userPrefs = UserLocalManage(requireContext())
        setUpTooolBar()
        bindInfo()
    }


    private fun bindInfo() {
        binding.apply {
            textUsername.text = userPrefs.getUser()?.name
            textGmail.text = userPrefs.getUser()?.email
            btnEdit.setOnClickListener {
                Toast.makeText(requireContext(), "Editar no disponible", Toast.LENGTH_SHORT).show()
            }
            btnMyPodcasts.setOnClickListener {
                Toast.makeText(requireContext(), "Mis podcasts no disponible", Toast.LENGTH_SHORT)
                    .show()
            }
            btnAccount.setOnClickListener {
                navigateToAccount()
            }
            btnHelp.setOnClickListener {
                navigateToHelp()
            }
            btnLogOut.setOnClickListener {
                navigateToLogOut()
            }
        }
    }

    private fun setUpTooolBar() {
        binding.topBar.mainToolbar.apply {
            title = "PROFILE"
            logo = null
            val bottomNav = requireActivity().findViewById<BottomNavigationView>(R.id.bottom_nav)
            setupTopBarWithBottomNav(bottomNav)
        }
    }

    private fun navigateToAccount() {
        findNavController().navigate(R.id.action_profileFragment_to_userAccountDetailFragment)
    }

    private fun navigateToHelp() {
        findNavController().navigate(R.id.action_profileFragment_to_userHelpFragment)
    }

    private fun navigateToLogOut() {
        findNavController().navigate(R.id.action_profileFragment_to_userLogOutFragment)
    }
}