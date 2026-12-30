package com.example.domain.loyalty

import kotlinx.serialization.Serializable

@Serializable
enum class LoyaltyTier(
    val minPoints: Int
) {
    BRONZE(0),
    SILVER(500),
    GOLD(1000)
    ;

    companion object {
        fun fromPoints(points: Int): LoyaltyTier = entries.findLast { points >= it.minPoints } ?: BRONZE
    }
}
