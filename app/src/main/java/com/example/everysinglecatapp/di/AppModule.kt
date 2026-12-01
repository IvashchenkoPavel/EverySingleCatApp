package com.example.everysinglecatapp.di

import android.content.Context
import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import com.example.everysinglecatapp.BuildConfig
import com.example.everysinglecatapp.data.local.CatDb
import com.example.everysinglecatapp.data.local.CatEntity
import com.example.everysinglecatapp.data.remote.CatApi
import com.example.everysinglecatapp.data.remote.CatRemoteMediator
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.create
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)

object AppModule {

    @Provides
    @Singleton
    fun provideCatsDatabase(@ApplicationContext context: Context) = CatDb.getInstance(context)

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        val interceptor = Interceptor { chain ->
            val builder = chain.request().newBuilder()
            val apiKey = BuildConfig.CAT_API_KEY
            if (apiKey.isNotBlank()) builder.addHeader("x-api-key", apiKey)
            chain.proceed(builder.build())
        }
        return OkHttpClient.Builder().addInterceptor(loggingInterceptor).addInterceptor(interceptor).build()
    }

    @Provides
    @Singleton
    fun provideCatsApi(client: OkHttpClient): CatApi {
        return Retrofit.Builder()
            .baseUrl(CatApi.BASE_URL)
            .client(client)
            .addConverterFactory(MoshiConverterFactory.create())
            .build()
            .create()
    }

    @OptIn(ExperimentalPagingApi::class)
    @Provides
    @Singleton
    fun provideCatsPager(catDb: CatDb, catApi: CatApi): Pager<Int, CatEntity> {
        return Pager(
            config = PagingConfig(pageSize = 20),
            remoteMediator = CatRemoteMediator(catDb = catDb, catApi = catApi),
            pagingSourceFactory = { catDb.catDao.pagingSource() }
        )

    }


}