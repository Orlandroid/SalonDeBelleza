package com.example.domain.transaction

import com.example.domain.util.generateUuid
import com.example.model.state.models.TransactionType
import kotlinx.serialization.Serializable

@Serializable
data class Transaction(
    val id: String = generateUuid(),
    val amount: Long = 0L,
    val transactionType: TransactionType = TransactionType.INITIAL_BALANCE,
    val description: String = "",
    val createdAt: Long = 0L
)
