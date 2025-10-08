package org.dpg.flow_elocuencias_app.acore.di

import org.dpg.flow_elocuencias_app.categoria.data.remote.CategoryApi
import org.dpg.flow_elocuencias_app.channel.data.remote.WordPressApiChannel
import org.dpg.flow_elocuencias_app.podcast.data.remote.WordPressApi
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitProvider {
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://elocuencias.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    fun provideWordPressApi(retrofit: Retrofit): WordPressApi {
        return retrofit.create(WordPressApi::class.java)
    }

    fun provideWordPressChannelAPi(retrofit: Retrofit): WordPressApiChannel {
        return retrofit.create(WordPressApiChannel::class.java)
    }
    fun provideCategoryApi(retrofit: Retrofit): CategoryApi {
        return retrofit.create(CategoryApi::class.java)
    }


}