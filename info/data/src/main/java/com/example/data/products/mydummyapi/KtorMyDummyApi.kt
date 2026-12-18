package com.example.data.products.mydummyapi

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class KtorMyDummyApi(
    private val client: HttpClient,
    private val baseUrl: String
) {
    suspend fun getProducts(): List<ProductMyDummyApi> =
        client.get("$baseUrl/products/").body()
}
