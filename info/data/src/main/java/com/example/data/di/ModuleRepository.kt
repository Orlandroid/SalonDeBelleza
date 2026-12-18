package com.example.data.di

import com.example.data.DefaultBusinessRepository
import com.example.data.api.WebServices
import com.example.data.database.daos.ProductDao
import com.example.data.products.CategoryRepositoryImpl
import com.example.data.products.ProductsRepositoryImpl
import com.example.data.products.commons.category.CategoryProviderResolver
import com.example.data.products.commons.product.ProductProviderResolver
import com.example.data.products.dummyjson.DummyJsonApiV2
import com.example.data.products.fakestore.FakeStoreApi
import com.example.data.products.mydummyapi.MyDummyApi
import com.example.data.products.platzy.PlatzyApi
import com.example.domain.repository.BusinessRepository
import com.example.domain.repository.CategoryRepository
import com.example.domain.repository.ProductsRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.ktor.client.HttpClient
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ModuleRepository {

    @Singleton
    @Provides
    fun provideProductsRepository(resolver: ProductProviderResolver): ProductsRepository = ProductsRepositoryImpl(resolver = resolver)

    @Singleton
    @Provides
    fun provideCategoriesRepository(categoryResolver: CategoryProviderResolver): CategoryRepository =
        CategoryRepositoryImpl(categoryResolver = categoryResolver)

    @Singleton
    @Provides
    fun provideFakeStoreApi(
        httpClient: HttpClient
    ): FakeStoreApi = com.example.data.products.fakestore.KtorFakeStoreApi(httpClient)

    @Singleton
    @Provides
    fun provideDummyJsonApiV2(
        httpClient: HttpClient
    ): DummyJsonApiV2 = com.example.data.products.dummyjson.KtorDummyJsonApi(httpClient)

    @Singleton
    @Provides
    fun provideMyDummyApi(
        httpClient: HttpClient
    ): MyDummyApi = com.example.data.products.mydummyapi.KtorMyDummyApi(httpClient)

    @Singleton
    @Provides
    fun providePlatzyApi(
        httpClient: HttpClient
    ): PlatzyApi = com.example.data.products.platzy.KtorPlatzyApi(httpClient)

    @Singleton
    @Provides
    fun provideBusinessRepository(
        productDao: ProductDao,
        webServices: WebServices
    ): BusinessRepository = DefaultBusinessRepository(productDao = productDao, webServices = webServices)
}
