package com.example.citassalon.presentacion

import androidx.lifecycle.ViewModel
import com.example.citassalon.presentacion.main.NetworkMonitor
import kotlinx.coroutines.flow.StateFlow

class MainViewModel
    constructor(
        private val networkMonitor: NetworkMonitor
    ) : ViewModel() {
        val isConnected: StateFlow<Boolean> = networkMonitor.isConnected

        init {
            networkMonitor.register()
        }

        fun checkConnection() {
            networkMonitor.forceCheck()
        }

        override fun onCleared() {
            super.onCleared()
            networkMonitor.unregister()
        }
    }
