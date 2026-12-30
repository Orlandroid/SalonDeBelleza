package com.example.domain.loyalty

import com.example.domain.util.currentTimeMillis
import com.example.domain.util.generateUuid
import kotlinx.serialization.Serializable

@Serializable
data class LoyaltyTransaction(
    val id: String = generateUuid(),
    val points: Int = 0,
    val type: LoyaltyTransactionType = LoyaltyTransactionType.APPOINTMENT_EARNED,
    val sourceId: String = "",
    val description: String = "",
    val createdAt: Long = currentTimeMillis()
)

@Serializable
enum class LoyaltyTransactionType {
    APPOINTMENT_EARNED,
    REWARD_REDEEMED,
    MARKETPLACE_PURCHASE,
    REVIEW_EARNED
}
