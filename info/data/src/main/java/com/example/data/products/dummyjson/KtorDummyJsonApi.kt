package com.example.data.products.dummyjson

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class KtorDummyJsonApi(
    private val client: HttpClient,
    private val baseUrl: String
) {
    suspend fun getProducts(): ProductsResponse =
        client.get("$baseUrl/products").body()
}
