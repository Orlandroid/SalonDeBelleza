package com.example.domain.loyalty

import com.example.domain.util.currentTimeMillis
import com.example.domain.util.generateUuid
import kotlinx.serialization.Serializable

@Serializable
data class PromotionCode(
    val id: String = generateUuid(),
    val code: String = "",
    val rewardId: String = "",
    val discountPercentage: Int = 0,
    val used: Boolean = false,
    val createdAt: Long = currentTimeMillis()
)
