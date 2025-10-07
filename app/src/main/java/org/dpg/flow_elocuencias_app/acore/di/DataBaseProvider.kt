package org.dpg.flow_elocuencias_app.acore.di

import android.content.Context
import androidx.room.Room
import org.dpg.flow_elocuencias_app.acore.db.ElocuenciasDataBase

object DataBaseProvider {
    fun provideDB(context: Context): ElocuenciasDataBase {
        return Room.databaseBuilder(
            context,
            ElocuenciasDataBase::class.java, "db-Sneakers-I"
        )
            .build()
    }
}