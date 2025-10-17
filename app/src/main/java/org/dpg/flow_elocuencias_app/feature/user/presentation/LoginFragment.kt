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
import androidx.navigation.fragment.findNavController
import org.dpg.flow_elocuencias_app.R
import org.dpg.flow_elocuencias_app.core.di.RetrofitProvider
import org.dpg.flow_elocuencias_app.databinding.FragmentLoginBinding
import org.dpg.flow_elocuencias_app.feature.user.data.AuthService
import org.dpg.flow_elocuencias_app.feature.user.data.JwtResponse
import org.dpg.flow_elocuencias_app.feature.user.data.UserLocalManage
import org.dpg.flow_elocuencias_app.feature.user.data.UserResponse
import org.dpg.flow_elocuencias_app.feature.user.domain.LoginRequest
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginFragment() : Fragment() {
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

        binding.editTextUsername.post {
            binding.editTextUsername.requestFocus()
            val imm =
                requireContext().getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.showSoftInput(binding.editTextUsername, InputMethodManager.SHOW_IMPLICIT)
        }
        binding.apply {
            buttonLogin.setOnClickListener {
                val username = binding.editTextUsername.text.toString()
                val password = binding.editTextPassword.text.toString()
                loginWordPress(username, password)
            }
            backButton.setOnClickListener {
                findNavController().navigateUp()
            }
        }

    }

    private fun loginWordPress(username: String, password: String) {
        val request = LoginRequest(username, password)

        authService.login(request).enqueue(object : Callback<JwtResponse> {
            override fun onResponse(call: Call<JwtResponse>, response: Response<JwtResponse>) {
                if (response.isSuccessful) {
                    val token = response.body()?.token
                    if (token != null) {
                        getCurrentUser(token)
                    } else {
                        Toast.makeText(
                            requireContext(),
                            "Usuario o contraseña incorrectos",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                } else {
                    Toast.makeText(
                        requireContext(),
                        "Usuario o contraseña incorrectos",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }

            override fun onFailure(call: Call<JwtResponse>, t: Throwable) {
                Toast.makeText(
                    requireContext(),
                    "Error de conexión: ${t.message}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        })
    }

    private fun getCurrentUser(token: String) {
        Log.d("LoginFragment", "Obteniendo datos del usuario con token: $token")

        authService.getCurrentUser("Bearer $token").enqueue(object : Callback<UserResponse> {
            override fun onResponse(call: Call<UserResponse>, response: Response<UserResponse>) {
                val user = response.body()!!
                userPrefs.saveUser(user, token)
                navigateToPodcastFragment()
            }

            override fun onFailure(call: Call<UserResponse>, t: Throwable) {
                Log.d("LoginFragment", "Error: ${t.message}")
            }
        })
    }

    fun navigateToPodcastFragment() {
        findNavController().navigate(R.id.action_loginFragment_to_loadingFragment)

    }

}