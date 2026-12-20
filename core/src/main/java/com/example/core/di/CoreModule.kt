package com.example.core.di

import com.example.core.AppointmentSession
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val coreModule = module {
    singleOf(::AppointmentSession)
}
