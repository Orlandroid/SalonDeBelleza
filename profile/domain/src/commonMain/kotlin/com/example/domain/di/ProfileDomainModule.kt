package com.example.domain.di

import com.example.domain.usecases.CancelAppointmentUseCase
import com.example.domain.usecases.GetUserInfoUseCase
import com.example.domain.usecases.SubmitAppointmentReviewUseCase
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.module

val profileDomainModule = module {
    factoryOf(::CancelAppointmentUseCase)
    factoryOf(::GetUserInfoUseCase)
    factoryOf(::SubmitAppointmentReviewUseCase)
}
