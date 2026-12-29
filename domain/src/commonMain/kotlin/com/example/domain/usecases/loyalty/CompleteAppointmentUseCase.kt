@file:Suppress("ktlint:standard:annotation")

package com.example.domain.usecases.loyalty

import com.example.domain.repository.AppointmentsRepository
import com.example.domain.repository.AuthRepository
import com.example.model.state.ApiResult
import com.example.model.state.getContent
import com.example.model.state.isError
import com.example.model.state.models.AppointmentStatus

class CompleteAppointmentUseCase(
    private val appointmentsRepository: AppointmentsRepository,
    private val earnPointsUseCase: EarnPointsUseCase,
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(appointmentId: String): ApiResult<Unit> {
        val appointmentResult = appointmentsRepository.getAppointmentById(appointmentId)
        if (appointmentResult.isError()) return ApiResult.Error()

        val appointment = appointmentResult.getContent()

        if (appointment.status == AppointmentStatus.COMPLETED) {
            return ApiResult.Error("Appointment already completed")
        }

        val updatedAppointment = appointment.copy(status = AppointmentStatus.COMPLETED)
        val updateResult =
            appointmentsRepository.updateAppointment(appointmentId, updatedAppointment)
        if (updateResult.isError()) return ApiResult.Error("Unable to update the Appointment")

        val userId = authRepository.getCurrentUserId()
            ?: return ApiResult.Error("User not authenticated")
        val points = appointment.total.filter { it.isDigit() }.toIntOrNull() ?: 0

        if (points > 0) {
            return earnPointsUseCase(
                userId = userId,
                pointsEarned = points,
                sourceId = appointment.idAppointment
            )
        }

        return ApiResult.Success(Unit)
    }
}
