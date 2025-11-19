package org.dpg.flow_elocuencias_app.feature.user.presentation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.dpg.flow_elocuencias_app.R
import org.dpg.flow_elocuencias_app.databinding.FragmentLoadingBinding
class LoadingFragment : Fragment() {
    private var _binding: FragmentLoadingBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLoadingBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        simulateLoading()

    }

    private fun simulateLoading() {
        lifecycleScope.launch {
            // Paso 1: fijar al 25% durante 3 segundos
            binding.circularProgressIndicator.progress = 25
            delay(3000)

            // Paso 2: avanzar de 25% → 100% en 7 segundos
            val start = 25
            val end = 100
            val duration = 2000L
            val stepTime = 100L
            val steps = (duration / stepTime).toInt()
            val increment = (end - start) / steps.toFloat()

            var progress = start.toFloat()
            repeat(steps) {
                progress += increment
                binding.circularProgressIndicator.progress = progress.toInt()
                delay(stepTime)
            }
            findNavController().navigate(R.id.action_loadingFragment_to_podcastFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}