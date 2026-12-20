package com.example.data.di

import com.example.data.TransactionRepositoryImp
import com.example.data.WalletRepositoryImplement
import com.example.domain.repository.WalletRepository
import com.example.domain.transaction.TransactionRepository
import com.google.firebase.database.FirebaseDatabase
import org.koin.core.qualifier.named
import org.koin.dsl.module

val walletDataModule = module {
    single(named("WalletRef")) { get<FirebaseDatabase>().reference.child("wallet") }
    single(named("TransactionsRef")) { get<FirebaseDatabase>().reference.child("transactions") }

    single<WalletRepository> {
        WalletRepositoryImplement(
            databaseReference = get(named("WalletRef")),
            firebaseAuth = get()
        )
    }

    single<TransactionRepository> {
        TransactionRepositoryImp(
            databaseReference = get(named("TransactionsRef")),
            firebaseAuth = get()
        )
    }
}
