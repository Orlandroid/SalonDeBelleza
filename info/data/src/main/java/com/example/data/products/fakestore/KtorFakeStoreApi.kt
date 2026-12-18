package com.example.data.products.fakestore

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class KtorFakeStoreApi(
    private val client: HttpClient,
    private val baseUrl: String
) {
    suspend fun getProducts(): List<FakeStoreProduct> =
        client.get("$baseUrl/products").body()

    suspend fun getSingleProduct(id: Int): FakeStoreProduct =
        client.get("$baseUrl/products/$id").body()

    suspend fun getCategories(): List<String> =
        client.get("$baseUrl/products/categories").body()

    suspend fun getProductsByCategory(categoria: String): List<FakeStoreProduct> =
        client.get("$baseUrl/products/category/$categoria").body()
}
