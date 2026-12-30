package com.example.domain.entities

import com.example.domain.util.currentTimeMillis
import com.example.domain.util.generateUuid
import kotlinx.serialization.Serializable

@Serializable
data class Review(
    val id: String = generateUuid(),
    val userId: String = "",
    val userName: String = "",
    val staffId: String = "",
    val staffName: String = "",
    val appointmentId: String = "",
    val rating: Int = 0,
    val comment: String = "",
    val createdAt: Long = currentTimeMillis()
)
