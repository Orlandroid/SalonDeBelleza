package com.example.citassalon.presentacion

import android.app.Application
import com.example.citassalon.presentacion.di.viewModelModule
import com.example.core.di.coreModule
import com.example.data.auth.authDataModule
import com.example.data.di.dataModule
import com.example.data.di.walletDataModule
import com.example.di.coroutineModule
import com.example.domain.di.authDomainModule
import com.example.domain.di.domainModule
import com.example.domain.di.infoDomainModule
import com.example.domain.di.profileDomainModule
import com.example.domain.usecases.walletDomainModule
import com.example.info.data.di.infoDataModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class Application : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@Application)
            modules(
                coroutineModule,
                coreModule,
                dataModule,
                infoDataModule,
                authDataModule,
                walletDataModule,
                domainModule,
                authDomainModule,
                infoDomainModule,
                profileDomainModule,
                walletDomainModule,
                viewModelModule
            )
        }
    }
}
