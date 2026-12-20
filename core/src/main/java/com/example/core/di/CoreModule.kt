package com.example.core.di

import com.example.core.AppointmentSession
import com.example.core.util.AndroidStringProvider
import com.example.core.util.StringProvider
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val coreModule = module {
    singleOf(::AppointmentSession)
    single<StringProvider> { AndroidStringProvider(androidContext()) }
}
