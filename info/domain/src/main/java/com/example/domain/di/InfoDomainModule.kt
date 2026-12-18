package com.example.domain.di

import com.example.domain.usecases.CheckoutCartUseCase
import com.example.domain.usecases.GetCartInfoUseCase
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.module

val infoDomainModule = module {
    factoryOf(::CheckoutCartUseCase)
    factoryOf(::GetCartInfoUseCase)
}
