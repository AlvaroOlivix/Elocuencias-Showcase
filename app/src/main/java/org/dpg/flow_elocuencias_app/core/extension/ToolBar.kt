package org.dpg.flow_elocuencias_app.core.extension

import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomnavigation.BottomNavigationView
import org.dpg.flow_elocuencias_app.R

fun MaterialToolbar.setupTopBarWithBottomNav(bottomNav: BottomNavigationView) {
    menu.clear()
    inflateMenu(R.menu.options_menu)

    setOnMenuItemClickListener { item ->
        when(item.itemId) {
            R.id.action_canales -> bottomNav.selectedItemId = R.id.fragmentChannelList
            R.id.action_podcast -> bottomNav.selectedItemId = R.id.fragmentPodcastList
            R.id.action_profile -> bottomNav.selectedItemId = R.id.fragmentUser
            else -> false
        }
        true
    }
}



