package com.example.domain.di

import com.example.domain.usecases.LoginUseCase
import com.example.domain.usecases.SaveUserInformationUseCase
import com.example.domain.usecases.SignInWithGoogleUseCase
import com.example.domain.usecases.SingUpUseCase
import com.example.domain.usecases.ValidateFormSignUpUseCase
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.module

val authDomainModule = module {
    factoryOf(::LoginUseCase)
    factoryOf(::SaveUserInformationUseCase)
    factoryOf(::SignInWithGoogleUseCase)
    factoryOf(::SingUpUseCase)
    factoryOf(::ValidateFormSignUpUseCase)
}
