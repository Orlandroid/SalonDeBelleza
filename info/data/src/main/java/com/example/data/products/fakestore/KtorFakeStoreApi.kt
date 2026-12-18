package com.example.data.products.fakestore

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class KtorFakeStoreApi
    @Inject
    constructor(
        private val client: HttpClient
    ) : FakeStoreApi {
        private val baseUrl = "https://fakestoreapi.com"

        override suspend fun getProducts(): List<FakeStoreProduct> =
            client
                .get("$baseUrl/products")
                .body()

        override suspend fun getSingleProduct(id: Int): FakeStoreProduct =
            client
                .get("$baseUrl/products/$id")
                .body()

        override suspend fun getCategories(): List<String> =
            client
                .get("$baseUrl/products/categories")
                .body()

        override suspend fun getProducts(categoria: String): List<FakeStoreProduct> =
            client
                .get("$baseUrl/products/category/$categoria")
                .body()
    }
