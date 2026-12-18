package com.example.data.products.mydummyapi

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class KtorMyDummyApi
    @Inject
    constructor(
        private val client: HttpClient
    ) : MyDummyApi {
        private val baseUrl = "https://api.mydummyapi.com/categories/"

        override suspend fun getProducts(): List<ProductMyDummyApi> =
            client
                .get("$baseUrl/products/")
                .body()
    }
