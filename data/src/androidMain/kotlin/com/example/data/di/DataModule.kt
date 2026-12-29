package com.example.data.di

import androidx.room.Room
import com.example.data.api.KtorClientProvider
import com.example.data.api.KtorWebServices
import com.example.data.api.WebServices
import com.example.data.database.SkedulyDatabase
import com.example.data.remote.AdminRepositoryImpl
import com.example.data.remote.AuthRepositoryImp
import com.example.data.remote.ReviewRepositoryImpl
import com.example.data.remote.appointments.AppointmentsRepositoryImpl
import com.example.data.remote.loyalty.LoyaltyRepositoryImpl
import com.example.data.remote.user.UserRepositoryImpl
import com.example.data.timeprovider.DefaultTimeProvider
import com.example.domain.UserPreferences
import com.example.domain.repository.AdminRepository
import com.example.domain.repository.AppointmentsRepository
import com.example.domain.repository.AuthRepository
import com.example.domain.repository.LoyaltyRepository
import com.example.domain.repository.ReviewRepository
import com.example.domain.repository.UserRepository
import com.example.domain.timeprovider.TimeProvider
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.storage.FirebaseStorage
import org.koin.core.qualifier.named
import org.koin.dsl.module

val dataModule = module {
    single<TimeProvider> { DefaultTimeProvider() }
    single { KtorClientProvider.client }
    single<WebServices> { KtorWebServices(get(), "https://raw.githubusercontent.com/Orlandroid/Resources_Repos/main") }

    single {
        Room.databaseBuilder(
            get(),
            SkedulyDatabase::class.java,
            "Skeduly"
        ).fallbackToDestructiveMigration().build()
    }

    single { get<SkedulyDatabase>().appointmentDao() }
    single { get<SkedulyDatabase>().productDao() }
    single { get<SkedulyDatabase>().categoryDao() }

    single { FirebaseAuth.getInstance() }
    single { FirebaseDatabase.getInstance() }
    single { FirebaseStorage.getInstance() }

    single(named("ReviewsRef")) { get<FirebaseDatabase>().reference.child("reviews") }
    single(named("AppointmentsRef")) {
        val auth = get<FirebaseAuth>()
        val db = get<FirebaseDatabase>()
        db.reference.child("Appointment").child(auth.uid ?: "")
    }
    single(named("UsersRef")) { get<FirebaseDatabase>().reference.child("users") }
    single(named("ImagesRef")) {
        val auth = get<FirebaseAuth>()
        val db = get<FirebaseDatabase>()
        db.reference.child("imageUser").child(auth.uid ?: "")
    }
    single(named("LoyaltyRef")) { get<FirebaseDatabase>().reference.child("loyalty") }
    single(named("LoyaltyTransactionsRef")) { get<FirebaseDatabase>().reference.child("loyaltyTransactions") }
    single(named("RewardsRef")) { get<FirebaseDatabase>().reference.child("rewards") }
    single(named("PromotionCodesRef")) { get<FirebaseDatabase>().reference.child("promotionCodes") }
    single(named("MasterScheduleRef")) { get<FirebaseDatabase>().reference.child("masterSchedule") }
    single(named("RootAppointmentsRef")) { get<FirebaseDatabase>().reference.child("Appointment") }

    single<AppointmentsRepository> {
        AppointmentsRepositoryImpl(
            databaseReference = get(named("AppointmentsRef")),
            webServices = get(),
            isBranchOpenUseCase = get(),
            masterScheduleRef = get(named("MasterScheduleRef"))
        )
    }
    single<UserRepository> {
        UserRepositoryImpl(
            databaseReference = get(named("UsersRef")),
            firebaseAuth = get(),
            firebaseStorage = get()
        )
    }
    single<AuthRepository> { AuthRepositoryImp(get()) }
    single<ReviewRepository> { ReviewRepositoryImpl(get(named("ReviewsRef"))) }
    single<AdminRepository> {
        AdminRepositoryImpl(
            firebaseAuth = get(),
            rootAppointmentsReference = get(named("RootAppointmentsRef"))
        )
    }
    single<LoyaltyRepository> {
        LoyaltyRepositoryImpl(
            loyaltyRef = get(named("LoyaltyRef")),
            loyaltyTransactionsRef = get(named("LoyaltyTransactionsRef")),
            rewardsRef = get(named("RewardsRef")),
            promotionCodesRef = get(named("PromotionCodesRef"))
        )
    }
}
