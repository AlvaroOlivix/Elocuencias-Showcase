package org.dpg.flow_elocuencias_app

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import org.dpg.flow_elocuencias_app.databinding.ActivityMainBinding
import org.dpg.flow_elocuencias_app.feature.user.data.UserLocalManage
import org.koin.android.ext.android.inject

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val userManager: UserLocalManage by inject()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        setUpView()

        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment?

        navHostFragment?.let { host ->
            val navController = host.navController

            if (userManager.isLoggedIn() && navController.currentDestination?.id != R.id.fragmentPodcastList) {
                navController.navigate(R.id.fragmentPodcastList)
            }
        }
    }

    private fun setUpView() {
        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController
        binding.apply {
            bottomNav.setupWithNavController(navController)
            navController.addOnDestinationChangedListener { _, destination, _ ->
                when (destination.id) {
                    R.id.startFragment -> bottomNav.visibility = View.GONE // 🔹 Oculto
                    R.id.searchView -> bottomNav.visibility = View.GONE // 🔹 Oculto
                    R.id.loginFragment -> bottomNav.visibility = View.GONE // 🔹 Oculto
                    R.id.loadingFragment -> bottomNav.visibility = View.GONE // 🔹 Oculto
                    else -> bottomNav.visibility = View.VISIBLE // 🔹 Visible
                }
            }
        }
    }
}