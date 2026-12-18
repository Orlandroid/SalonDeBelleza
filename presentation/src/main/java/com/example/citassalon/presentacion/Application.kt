package com.example.citassalon.presentacion

import android.app.Application
import com.example.data.di.dataModule
import com.example.info.data.di.infoDataModule
import dagger.hilt.android.HiltAndroidApp
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

@HiltAndroidApp
class Application : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@Application)
            modules(dataModule, infoDataModule)
        }
    }
}
