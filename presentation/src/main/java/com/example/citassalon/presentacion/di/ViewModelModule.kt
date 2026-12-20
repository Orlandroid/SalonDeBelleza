package com.example.citassalon.presentacion.di

import com.example.admin.admin.AdminViewModel
import com.example.auth.forgetpassword.ForgetPasswordViewModel
import com.example.auth.login.LoginViewModel
import com.example.auth.signup.SignUpViewModel
import com.example.auth.splashscreen.SplashScreenViewModel
import com.example.branches.branches.BranchViewModel
import com.example.citassalon.presentacion.MainViewModel
import com.example.citassalon.presentacion.main.NetworkMonitor
import com.example.citassalon.presentacion.worker.ReminderManagerImpl
import com.example.domain.repository.ReminderManager
import com.example.info.cart.CartViewModel
import com.example.info.oursttaf.OurStaffViewModel
import com.example.info.products.categories.CategoriesViewModel
import com.example.info.products.detalleproducto.DetailProductViewModel
import com.example.info.products.products.ProductsViewModel
import com.example.info.sucursal.BranchInfoViewModel
import com.example.loyalty.loyalityTransactions.LoyaltyHistoryViewModel
import com.example.loyalty.rewards.RewardsViewModel
import com.example.profile.historialcitas.AppointmentHistoryViewModel
import com.example.profile.historialdetail.HistoryDetailViewModel
import com.example.profile.profile.ProfileViewModel
import com.example.profile.userprofile.UserProfileViewModel
import com.example.scheduleappointment.detailstaff.DetailStaffViewModel
import com.example.scheduleappointment.home.HomeViewModel
import com.example.scheduleappointment.schedule.ScheduleScreenViewmodel
import com.example.scheduleappointment.scheduleconfirmation.ConfirmScheduleViewModel
import com.example.scheduleappointment.schedulestaff.ScheduleStaffViewmodel
import com.example.scheduleappointment.service.ServiceViewModel
import com.example.wallet.balance.BalanceViewmodel
import com.example.wallet.transactions.TransactionViewmodel
import com.example.wallet.transactionsdetails.TransactionDetailViewmodel
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModelOf
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val viewModelModule = module {
    singleOf(::NetworkMonitor)
    single<ReminderManager> { ReminderManagerImpl(androidContext()) }
    viewModelOf(::MainViewModel)
    viewModelOf(::AdminViewModel)
    viewModelOf(::BranchViewModel)
    viewModelOf(::ForgetPasswordViewModel)
    viewModelOf(::LoginViewModel)
    viewModelOf(::SignUpViewModel)
    viewModelOf(::SplashScreenViewModel)
    viewModelOf(::CartViewModel)
    viewModelOf(::OurStaffViewModel)
    viewModelOf(::CategoriesViewModel)
    viewModelOf(::DetailProductViewModel)
    viewModelOf(::ProductsViewModel)
    viewModelOf(::BranchInfoViewModel)
    viewModelOf(::LoyaltyHistoryViewModel)
    viewModelOf(::RewardsViewModel)
    viewModelOf(::AppointmentHistoryViewModel)
    viewModelOf(::HistoryDetailViewModel)
    viewModelOf(::ProfileViewModel)
    viewModelOf(::UserProfileViewModel)
    viewModelOf(::DetailStaffViewModel)
    viewModelOf(::HomeViewModel)
    viewModelOf(::ScheduleScreenViewmodel)
    viewModelOf(::ConfirmScheduleViewModel)
    viewModelOf(::ScheduleStaffViewmodel)
    viewModelOf(::ServiceViewModel)
    viewModelOf(::BalanceViewmodel)
    viewModelOf(::TransactionViewmodel)
    viewModelOf(::TransactionDetailViewmodel)
}
