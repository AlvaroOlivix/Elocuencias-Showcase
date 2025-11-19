package org.dpg.flow_elocuencias_app.feature.user.presentation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.DialogFragment
import org.dpg.flow_elocuencias_app.R
import org.dpg.flow_elocuencias_app.databinding.FragmentUserAccountDetailBinding
import org.dpg.flow_elocuencias_app.feature.user.data.UserLocalManage

class UserAccountDetailFragment : DialogFragment(R.layout.fragment_user_account_detail) {

    private var _binding: FragmentUserAccountDetailBinding? = null
    private val binding get() = _binding!!
    private lateinit var userPrefs: UserLocalManage

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentUserAccountDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        userPrefs = UserLocalManage(requireContext())
        bindUserInfo()
    }

    private fun bindUserInfo() {
        val user = userPrefs.getUser() ?: return

        binding.apply {
            textId.text = user.id
            textName.text = user.name
            textSlug.text = user.slug
            textEmail.text = user.email
            textRoles.text = user.roles?.joinToString(", ") ?: "No roles"
            textCapabilities.text = user.capabilities
                ?.filter { it.value }
                ?.keys
                ?.joinToString(", ")
                ?: "No capabilities"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}