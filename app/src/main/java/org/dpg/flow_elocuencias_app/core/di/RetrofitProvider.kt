package org.dpg.flow_elocuencias_app.core.di

import org.dpg.flow_elocuencias_app.feature.category.data.remote.CategoryApi
import org.dpg.flow_elocuencias_app.feature.channel.data.remote.WordPressApiChannel
import org.dpg.flow_elocuencias_app.feature.comment.data.remote.WpCommentApi
import org.dpg.flow_elocuencias_app.podcast.data.remote.WordPressApi
import org.dpg.flow_elocuencias_app.feature.user.data.AuthService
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
    fun provideCommentApi(retrofit: Retrofit): WpCommentApi {
        return retrofit.create(WpCommentApi::class.java)
    }
    fun provideAuthService(retrofit: Retrofit): AuthService {
        return retrofit.create(AuthService::class.java)
    }

}