package org.dpg.flow_elocuencias_app.feature.user.presentation

import android.content.Context
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.InputMethodManager
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import kotlinx.coroutines.launch
import org.dpg.flow_elocuencias_app.R
import org.dpg.flow_elocuencias_app.core.di.RetrofitProvider
import org.dpg.flow_elocuencias_app.databinding.FragmentLoginBinding
import org.dpg.flow_elocuencias_app.feature.user.data.AuthService
import org.dpg.flow_elocuencias_app.feature.user.data.UserLocalManage
import org.dpg.flow_elocuencias_app.feature.user.domain.LoginRequest
import retrofit2.HttpException

class LoginFragment : Fragment() {
    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!

    private lateinit var authService: AuthService
    private lateinit var userPrefs: UserLocalManage


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        val view = binding.root
        return view
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        authService = RetrofitProvider.provideAuthService(RetrofitProvider.provideRetrofit())
        userPrefs = UserLocalManage(requireContext())

        binding.buttonLogin.setOnClickListener {
            val username = binding.editTextUsername.text.toString()
            val password = binding.editTextPassword.text.toString()
            loginWordPress(username, password)
        }

        binding.backButton.setOnClickListener {
            findNavController().navigateUp()
        }

        binding.editTextUsername.requestFocus()

        val imm =
            requireContext().getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        imm.showSoftInput(binding.editTextUsername, InputMethodManager.SHOW_IMPLICIT)

    }

    private fun loginWordPress(username: String, password: String) {
        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val request = LoginRequest(username, password)
                val jwtResponse = authService.login(request)
                val token = jwtResponse.token

                val userResponseResult = authService.getCurrentUser("Bearer $token")
                if (userResponseResult.isSuccessful && userResponseResult.body() != null) {
                    val userResponse = userResponseResult.body()!!
                    val completeUser = userResponse.copy(email = jwtResponse.userEmail)
                    userPrefs.saveUser(completeUser, token)
                    navigateToPodcastFragment()
                } else {
                    showToast("Error al obtener el usuario.")
                }

            } catch (e: HttpException) {
                showToast("Usuario o contraseña incorrectos.")
                Log.e("LoginFragment", "Error de autenticación: ${e.message()}")
            } catch (e: Exception) {
                showToast("Error de conexión: ${e.localizedMessage}")
            }
        }
    }


    private fun showToast(msg: String) {
        Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
    }

    private fun navigateToPodcastFragment() {
        findNavController().navigate(R.id.action_loginFragment_to_loadingFragment)
    }

}