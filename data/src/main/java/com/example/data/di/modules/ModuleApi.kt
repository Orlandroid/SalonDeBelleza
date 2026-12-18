package com.example.data.di.modules

import com.example.data.api.KtorClientProvider
import com.example.data.api.KtorWebServices
import com.example.data.api.WebServices
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.ktor.client.HttpClient
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ModuleApi {

    @Singleton
    @Provides
    fun provideHttpClient(): HttpClient = KtorClientProvider.client

    @Singleton
    @Provides
    fun provideWebServices(httpClient: HttpClient): WebServices = KtorWebServices(httpClient)
}
