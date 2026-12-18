package com.example.data.api

import com.example.data.remote.model.BranchesResponseDto
import com.example.data.remote.model.DummyUsersResponseDto
import com.example.data.remote.model.ServiceDto
import com.example.data.remote.model.StaffDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class KtorWebServices(
    private val client: HttpClient,
    private val baseUrl: String
) {
    suspend fun getServicios(): List<ServiceDto> =
        client.get("$baseUrl/servicios").body()

    suspend fun getSucursales(): BranchesResponseDto =
        client.get("$baseUrl/Skeduly/Sucursales.json").body()

    suspend fun getStaff(): List<StaffDto> =
        client.get("$baseUrl/staffs").body()

    suspend fun getStaffUsers(url: String): DummyUsersResponseDto =
        client.get(url).body()
}
