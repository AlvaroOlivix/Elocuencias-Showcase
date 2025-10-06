package org.dpg.flow_elocuencias_app.core.di

import org.dpg.flow_elocuencias_app.channel.data.remote.WordPressApiChannel
import org.dpg.flow_elocuencias_app.podcast.data.remote.WordPressApi
import org.koin.core.annotation.ComponentScan
import org.koin.core.annotation.Module
import org.koin.core.annotation.Single
import retrofit2.Retrofit

@Module
@ComponentScan("org.dpg.flow_elocuencias_app")
class AppModule {

    @Single
    fun provideRetrofit(): Retrofit {
        return RetrofitProvider.provideRetrofit()
    }

    @Single
    fun provideWordPressApi(retrofit: Retrofit): WordPressApi {
        return RetrofitProvider.provideWordPressApi(retrofit)
    }
    @Single
    fun provideWordPressChannelAPi(retrofit: Retrofit): WordPressApiChannel {
        return RetrofitProvider.provideWordPressChannelAPi(retrofit)
    }
}