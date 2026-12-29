package com.example.domain.usecases

import com.example.domain.repository.WalletRepository
import com.example.domain.transaction.Transaction
import com.example.domain.transaction.TransactionRepository
import com.example.domain.util.generateUuid
import com.example.model.state.ApiResult
import com.example.model.state.getContent
import com.example.model.state.isError
import com.example.model.state.models.TransactionType

class PurchaseProductsUseCase(
    private val walletRepository: WalletRepository,
    private val transactionRepository: TransactionRepository
) {
    suspend operator fun invoke(
        amount: Long,
        transactionType: TransactionType,
        description: String
    ): ApiResult<Unit> {
        val balanceResult = walletRepository.getWallet()
        if (balanceResult.isError()) {
            return ApiResult.Error("Unable to make the purchase")
        }
        val currentBalance = balanceResult.getContent().balance
        if (currentBalance < amount) {
            return ApiResult.Error("Insufficient balance")
        }
        val newBalance = currentBalance - amount
        val updateResult = walletRepository.updateBalance(newBalance)
        if (updateResult.isError()) {
            return ApiResult.Error("Unable to update balance")
        }
        val transactionResult =
            transactionRepository.createTransaction(
                transaction =
                    Transaction(
                        id = generateUuid(),
                        amount = amount,
                        transactionType = transactionType,
                        description = description,
                        createdAt = 0L
                    )
            )
        if (transactionResult.isError()) {
            return ApiResult.Error("Creation of transaction fail")
        }

        return ApiResult.Success(Unit)
    }
}
