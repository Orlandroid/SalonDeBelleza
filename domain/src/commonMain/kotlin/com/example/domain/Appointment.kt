package com.example.domain

import com.example.model.state.models.AppointmentStatus
import kotlinx.serialization.Serializable

@Serializable
data class Appointment(
    val idAppointment: String = "",
    val service: String = "",
    val branch: String = "",
    val employee: String = "",
    val employeeId: String = "",
    val date: String = "",
    val hour: String = "",
    val id: String = "",
    val total: String = "",
    val clientName: String = "",
    val status: AppointmentStatus = AppointmentStatus.CONFIRMED
)
