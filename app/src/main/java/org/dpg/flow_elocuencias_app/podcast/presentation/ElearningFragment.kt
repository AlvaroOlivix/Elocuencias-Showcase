package org.dpg.flow_elocuencias_app.podcast.presentation

import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import org.dpg.flow_elocuencias_app.R
import org.dpg.flow_elocuencias_app.databinding.Fragment2Binding

class ElearningFragment : Fragment(R.layout.fragment_2) {

    private var _binding: Fragment2Binding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = Fragment2Binding.bind(view)

        // Bounce del icono
        val bounce = ObjectAnimator.ofFloat(binding.imgConstruction, "translationY", -10f, 10f)
        bounce.duration = 500
        bounce.repeatCount = ObjectAnimator.INFINITE
        bounce.repeatMode = ValueAnimator.REVERSE
        bounce.start()

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}