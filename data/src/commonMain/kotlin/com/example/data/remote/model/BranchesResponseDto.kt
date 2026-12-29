package com.example.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class BranchesResponseDto(
    @SerialName("sucursales")
    val sucursales: List<NegoInfoDto> = emptyList()
)

@Serializable
data class NegoInfoDto(
    @SerialName("sucursal")
    val sucursal: SucursalDto,
    @SerialName("staffs")
    val staffs: List<StaffDto> = emptyList(),
    @SerialName("services")
    val services: List<ServiceDto> = emptyList()
)

@Serializable
data class SucursalDto(
    @SerialName("id")
    val id: String = "",
    @SerialName("lat")
    val lat: String = "",
    @SerialName("long")
    val long: String = "",
    @SerialName("name")
    val name: String = "",
    @SerialName("schedule")
    val schedule: ScheduleDto,
    @SerialName("isOpen")
    val isOpen: Boolean = false
)

@Serializable
data class ScheduleDto(
    @SerialName("morning_open")
    val morningOpen: String = "",
    @SerialName("morning_close")
    val morningClose: String = "",
    @SerialName("afternoon_open")
    val afternoonOpen: String = "",
    @SerialName("afternoon_close")
    val afternoonClose: String = ""
)

@Serializable
data class ServiceDto(
    @SerialName("id")
    val id: String = "",
    @SerialName("name")
    val name: String = "",
    @SerialName("precio")
    val precio: Int = 0,
    @SerialName("durationInMinutes")
    val durationInMinutes: Int = 0,
    @SerialName("isSelect")
    val isSelect: Boolean = false
)

@Serializable
data class StaffDto(
    @SerialName("initials")
    val initials: String = "",
    @SerialName("id")
    val id: String = "",
    @SerialName("image_url")
    val imageUrl: String = "",
    @SerialName("nombre")
    val name: String? = null,
    @SerialName("sexo")
    val gender: String = "",
    @SerialName("valoracion")
    val rating: Int = 0
)
