package com.example.data.products.dummyjson

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class KtorDummyJsonApi
    constructor(
        private val client: HttpClient
    ) : DummyJsonApiV2 {
        private val baseUrl = "https://dummyjson.com/"

        override suspend fun getProducts(): ProductsResponse =
            client
                .get("$baseUrl/products")
                .body()
    }
