package org.dpg.flow_elocuencias_app.core

import android.app.Application
import com.google.android.gms.ads.MobileAds
import org.dpg.flow_elocuencias_app.core.di.AppModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin
import org.koin.ksp.generated.module

class ElocuenciasApp : Application() {
    override fun onCreate() {
        super.onCreate()
        MobileAds.initialize(this)

        startKoin {
            androidContext(this@ElocuenciasApp)
            // Load modules
            modules(AppModule().module)
        }
    }
}