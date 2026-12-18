package com.example.data.di.modules

import com.example.data.BuildConfig
import com.example.data.api.KtorClientProvider
import com.example.data.api.KtorWebServices
import com.example.data.api.WebServices
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.ktor.client.HttpClient
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ModuleApi {
    private const val RETROFIT_DUMMY_JSON = "DummyJson"
    private const val CONNECT_TIMEOUT = 60L
    private const val READ_TIMEOUT = 60L
    private const val WRITE_TIMEOUT = 30L

    @Singleton
    @Provides
    fun provideHttpClient(): HttpClient = KtorClientProvider.client

    @Singleton
    @Provides
    fun provideWebServices(httpClient: HttpClient): WebServices = KtorWebServices(httpClient)

    @Singleton
    @Provides
    fun provideOkHttpClient(): OkHttpClient {
        val builder =
            OkHttpClient
                .Builder()
                .connectTimeout(CONNECT_TIMEOUT, TimeUnit.SECONDS)
                .readTimeout(READ_TIMEOUT, TimeUnit.SECONDS)
                .writeTimeout(WRITE_TIMEOUT, TimeUnit.SECONDS)
                .retryOnConnectionFailure(true)

        if (BuildConfig.DEBUG) {
            val loggingInterceptor =
                HttpLoggingInterceptor().apply {
                    level = HttpLoggingInterceptor.Level.BODY
                }
            builder.addInterceptor(loggingInterceptor)
        }

        return builder.build()
    }

    private fun createRetrofit(
        okHttpClient: OkHttpClient,
        baseUrl: String
    ) = Retrofit
        .Builder()
        .baseUrl(baseUrl)
        .addConverterFactory(GsonConverterFactory.create())
        .client(okHttpClient)
        .build()

    @Singleton
    @Provides
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit = createRetrofit(okHttpClient, BuildConfig.API_BASE_URL_BRANCHES)

    @Singleton
    @Provides
    @Named(RETROFIT_DUMMY_JSON)
    fun provideRetroDummyJson(okHttpClient: OkHttpClient): Retrofit = createRetrofit(okHttpClient, BuildConfig.API_BASE_URL_DUMMY_JSON)
}
