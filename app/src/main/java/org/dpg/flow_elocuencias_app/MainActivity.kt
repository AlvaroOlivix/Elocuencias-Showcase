package org.dpg.flow_elocuencias_app

import android.os.Bundle
import android.view.MenuItem
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.findNavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import kotlinx.coroutines.launch
import org.dpg.flow_elocuencias_app.databinding.ActivityMainBinding
import org.dpg.flow_elocuencias_app.feature.channel.presentation.ChannelFragmentList
import org.dpg.flow_elocuencias_app.feature.user.data.UserLocalManage
import org.dpg.flow_elocuencias_app.feature.user.presentation.UserFragment
import org.dpg.flow_elocuencias_app.podcast.presentation.PodcastFragmentList
import org.dpg.flow_elocuencias_app.podcast.presentation.PodcastMiniPlayerViewModel
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val miniPlayerViewModel: PodcastMiniPlayerViewModel by viewModel()
    private val userManager: UserLocalManage by inject()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setUpNavController()
        observeMiniPlayer()
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.action_podcast -> {
                replaceFragment(PodcastFragmentList())
                return true
            }

            R.id.action_canales -> {
                replaceFragment(ChannelFragmentList())
                return true
            }

            R.id.action_profile -> {
                replaceFragment(UserFragment())
                return true
            }
        }
        return super.onOptionsItemSelected(item)
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.nav_host_fragment, fragment)
            .addToBackStack(null)
            .commit()
    }


    private fun setUpNavController() {
        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController
        binding.bottomNav.setupWithNavController(navController)
        navController.addOnDestinationChangedListener { _, destination, _ ->
            binding.bottomNav.visibility =
                if (destination.id in setOf(
                        R.id.startFragment,
                        R.id.loginFragment,
                        R.id.loadingFragment,
                        R.id.searchFragment
                    )
                ) {
                    View.GONE
                } else View.VISIBLE
        }
        if (userManager.isLoggedIn() && navController.currentDestination?.id != R.id.fragmentPodcastList) {
            navController.navigate(R.id.fragmentPodcastList)
        }
    }

    private fun observeMiniPlayer() {
        lifecycleScope.launch {
            miniPlayerViewModel.uiState.collect { state ->
                val shouldShow = state.showMiniPlayer && !isExcludedFragment()
                binding.miniPlayerContainer.visibility =
                    if (shouldShow) View.VISIBLE else View.GONE
            }
        }
    }

    private fun isExcludedFragment(): Boolean {
        val navController = findNavController(R.id.nav_host_fragment)
        return navController.currentDestination?.id in setOf(R.id.startFragment, R.id.loginFragment)
    }
}
