package com.example.domain.di

import com.example.domain.usecases.CreateWalletUseCase
import com.example.domain.usecases.GetAdminDashboardDataUseCase
import com.example.domain.usecases.GetAvailableSlotsUseCase
import com.example.domain.usecases.GetStaffRatingUseCase
import com.example.domain.usecases.IsBranchOpenUseCase
import com.example.domain.usecases.PurchaseProductsUseCase
import com.example.domain.usecases.RefundAppointmentUseCase
import com.example.domain.usecases.SaveAppointmentUseCase
import com.example.domain.usecases.loyalty.CompleteAppointmentUseCase
import com.example.domain.usecases.loyalty.EarnPointsUseCase
import com.example.domain.usecases.loyalty.RedeemRewardUseCase
import com.example.domain.usecases.loyalty.VerifyPromoCodeUseCase
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.module

val domainModule = module {
    factoryOf(::CreateWalletUseCase)
    factoryOf(::GetAdminDashboardDataUseCase)
    factoryOf(::GetAvailableSlotsUseCase)
    factoryOf(::GetStaffRatingUseCase)
    factoryOf(::IsBranchOpenUseCase)
    factoryOf(::PurchaseProductsUseCase)
    factoryOf(::RefundAppointmentUseCase)
    factoryOf(::SaveAppointmentUseCase)
    factoryOf(::CompleteAppointmentUseCase)
    factoryOf(::EarnPointsUseCase)
    factoryOf(::RedeemRewardUseCase)
    factoryOf(::VerifyPromoCodeUseCase)
}
