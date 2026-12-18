package com.example.data.api

import com.example.data.remote.model.BranchesResponseDto
import com.example.data.remote.model.DummyUsersResponseDto
import com.example.data.remote.model.ServiceDto
import com.example.data.remote.model.StaffDto

interface WebServices {
    suspend fun getServicios(): List<ServiceDto>

    suspend fun getSucursales(): BranchesResponseDto

    suspend fun getStaff(): List<StaffDto>

    suspend fun getStaffUsers(
        url: String
    ): DummyUsersResponseDto
}
