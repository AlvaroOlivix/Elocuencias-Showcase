package org.dpg.flow_elocuencias_app.acore

import android.app.Application
import org.dpg.flow_elocuencias_app.acore.di.AppModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin
import org.koin.ksp.generated.module

class ElocuenciasApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@ElocuenciasApp)
            // Load modules
            modules(AppModule().module)
        }
    }
}