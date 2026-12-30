package com.example.model.state.models

import kotlinx.serialization.Serializable

@Serializable
enum class TransactionType {
    INITIAL_BALANCE,
    SERVICE_PAYMENT,
    UNKNOWN,
    MARKETPLACE_PURCHASE,
    DAILY_REWARD,
    APPOINTMENT_REWARD,
    REFUND,
    BONUS
}
