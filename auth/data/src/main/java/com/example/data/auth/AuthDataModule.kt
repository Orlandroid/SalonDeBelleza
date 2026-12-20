package com.example.data.auth

import com.example.data.AndroidEmailValidator
import com.example.data.MainPasswordValidator
import com.example.domain.UserPreferences
import com.example.domain.interfaces.EmailValidator
import com.example.domain.interfaces.PasswordValidator
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val authDataModule = module {
    single<UserPreferences> { LoginPreferences(androidContext()) }
    singleOf(::AndroidEmailValidator) bind EmailValidator::class
    singleOf(::MainPasswordValidator) bind PasswordValidator::class
}
