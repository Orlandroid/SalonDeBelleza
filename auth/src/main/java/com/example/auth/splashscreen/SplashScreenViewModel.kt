package com.example.auth.splashscreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain.UserPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

data class SplashScreenUiState(
    val isLoading: Boolean = true,
    val isUserLoggedIn: Boolean = false,
    val isDeviceRooted: Boolean = false
)

class SplashScreenViewModel constructor(
    private val userPreferences: UserPreferences
) : ViewModel() {
    private val _state: MutableStateFlow<SplashScreenUiState> =
        MutableStateFlow(SplashScreenUiState())
    val state =
        _state
            .onStart {
                val rooted = RootChecker.isDeviceRooted()
                if (rooted) {
                    _state.update { it.copy(isLoading = false, isDeviceRooted = true) }
                } else {
                    val isUserLoggedIn = userPreferences.isUserLoggedIn()
                    _state.update { it.copy(isUserLoggedIn = isUserLoggedIn, isLoading = false) }
                }
            }.stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = SplashScreenUiState()
            )
}
