package com.example.data.api

import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.http.ContentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

object KtorClientProvider {
    private val jsonConfig = Json {
        ignoreUnknownKeys = true
        isLenient = true
        coerceInputValues = true
    }

    val client =
        HttpClient(CIO) {
            install(ContentNegotiation) {
                json(jsonConfig, ContentType.Application.Json)
                json(jsonConfig, ContentType.Text.Plain)
                json(jsonConfig, ContentType.Any)
            }
            install(Logging) {
                level = LogLevel.INFO
            }
        }
}
