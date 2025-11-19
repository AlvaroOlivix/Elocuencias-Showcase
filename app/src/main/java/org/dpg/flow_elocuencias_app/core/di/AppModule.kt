package org.dpg.flow_elocuencias_app.core.di

import android.content.Context
import org.dpg.flow_elocuencias_app.core.db.ElocuenciasDataBase
import org.dpg.flow_elocuencias_app.feature.category.data.remote.CategoryApi
import org.dpg.flow_elocuencias_app.feature.channel.data.remote.WordPressApiChannel
import org.dpg.flow_elocuencias_app.feature.comment.data.remote.WpCommentApi
import org.dpg.flow_elocuencias_app.feature.user.data.UserLocalManage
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

    @Single
    fun provideCategoryApi(retrofit: Retrofit): CategoryApi {
        return RetrofitProvider.provideCategoryApi(retrofit)
    }
    @Single
    fun provideCommentsApi(retrofit: Retrofit): WpCommentApi {
        return RetrofitProvider.provideCommentApi(retrofit)
    }

    @Single
    fun provideDb(context: Context): ElocuenciasDataBase {
        return DataBaseProvider.provideDB(context)
    }

    @Single
    fun providePodcastDao(db: ElocuenciasDataBase) = db.podcastDao()

    @Single
    fun provideCacheInfoDao(db: ElocuenciasDataBase) = db.cacheInfoDao()

    @Single
    fun provideChannelDao(db: ElocuenciasDataBase) = db.channelDao()

    @Single
    fun provideoUserLocalManage(context: Context) = UserLocalManage(context)

}