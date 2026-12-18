package com.example.data.products.platzy

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class KtorPlatzyApi
    @Inject
    constructor(
        private val client: HttpClient
    ) : PlatzyApi {
        private val baseUrl = "https://api.escuelajs.co"

        override suspend fun getProducts(): List<ProductPlatzi> =
            client
                .get("$baseUrl/api/v1/products")
                .body()

        override suspend fun getSingleProduct(id: Int): ProductPlatzi =
            client
                .get("$baseUrl/api/v1/products/$id")
                .body()

        override suspend fun getCategories(): List<PlaztlyCategory> =
            client
                .get("$baseUrl/api/v1/categories")
                .body()

        override suspend fun getProductsByCategory(categoryId: String): List<ProductPlatzi> =
            client
                .get("$baseUrl/api/v1/products") {
                    parameter("categoryId", categoryId)
                }.body()
    }
