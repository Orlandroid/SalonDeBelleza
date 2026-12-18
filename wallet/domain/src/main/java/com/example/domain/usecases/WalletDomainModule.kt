package com.example.domain.usecases

import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.module

val walletDomainModule = module {
    factoryOf(::GetBalanceUseCase)
}
