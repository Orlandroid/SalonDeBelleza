package com.example.model.state.models

import kotlinx.serialization.Serializable

@Serializable
enum class AppointmentStatus {
    CONFIRMED,
    COMPLETED,
    CANCELLED
}
