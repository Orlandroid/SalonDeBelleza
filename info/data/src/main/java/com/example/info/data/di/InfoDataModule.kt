package com.example.info.data.di

import com.example.data.DefaultBusinessRepository
import com.example.data.products.CategoryRepositoryImpl
import com.example.data.products.ProductsRepositoryImpl
import com.example.data.products.commons.category.CategoryProviderResolver
import com.example.data.products.commons.product.ProductProviderResolver
import com.example.data.products.dummyjson.DummyJsonApiV2
import com.example.data.products.dummyjson.DummyJsonProductProvider
import com.example.data.products.dummyjson.KtorDummyJsonApi
import com.example.data.products.fakestore.FakeStoreApi
import com.example.data.products.fakestore.FakeStoreCategoryProvider
import com.example.data.products.fakestore.FakeStoreProductProvider
import com.example.data.products.fakestore.KtorFakeStoreApi
import com.example.data.products.mydummyapi.KtorMyDummyApi
import com.example.data.products.mydummyapi.MyDummyApi
import com.example.data.products.mydummyapi.MyDummyProductProvider
import com.example.data.products.platzy.KtorPlatzyApi
import com.example.data.products.platzy.PlatzyApi
import com.example.data.products.platzy.PlatzyCategoryProvider
import com.example.data.products.platzy.PlatzyProductProvider
import com.example.domain.repository.BusinessRepository
import com.example.domain.repository.CategoryRepository
import com.example.domain.repository.ProductsRepository
import org.koin.dsl.module

val infoDataModule = module {
    single<FakeStoreApi> { KtorFakeStoreApi(get()) }
    single<DummyJsonApiV2> { KtorDummyJsonApi(get()) }
    single<MyDummyApi> { KtorMyDummyApi(get()) }
    single<PlatzyApi> { KtorPlatzyApi(get()) }

    single { DummyJsonProductProvider(get()) }
    single { FakeStoreProductProvider(get()) }
    single { PlatzyProductProvider(get()) }
    single { MyDummyProductProvider(get()) }

    single { FakeStoreCategoryProvider(get()) }
    single { PlatzyCategoryProvider(get()) }

    single { ProductProviderResolver(get(), get(), get(), get()) }
    single { CategoryProviderResolver(get(), get()) }

    single<ProductsRepository> { ProductsRepositoryImpl(get()) }
    single<CategoryRepository> { CategoryRepositoryImpl(get()) }
    single<BusinessRepository> { DefaultBusinessRepository(get(), get()) }
}
