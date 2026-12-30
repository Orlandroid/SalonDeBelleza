package com.example.data.remote.model

import kotlinx.serialization.Serializable

@Serializable
data class UserInfoFirebaseDto(
    val birthDay: String = "",
    val email: String = "",
    val name: String = "",
    val password: String = "",
    val phone: String = "",
    val role: String = "CUSTOMER"
)
