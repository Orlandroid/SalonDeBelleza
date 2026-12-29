package com.example.domain.util

actual fun generateUuid(): String = java.util.UUID.randomUUID().toString()
