package com.example.data.products.platzy

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class KtorPlatzyApi(
    private val client: HttpClient,
    private val baseUrl: String
) {
    suspend fun getProducts(): List<ProductPlatzi> =
        client.get("$baseUrl/api/v1/products").body()

    suspend fun getSingleProduct(id: Int): ProductPlatzi =
        client.get("$baseUrl/api/v1/products/$id").body()

    suspend fun getCategories(): List<PlaztlyCategory> =
        client.get("$baseUrl/api/v1/categories").body()

    suspend fun getProductsByCategory(categoryId: String): List<ProductPlatzi> =
        client.get("$baseUrl/api/v1/products") {
            parameter("categoryId", categoryId)
        }.body()
}
