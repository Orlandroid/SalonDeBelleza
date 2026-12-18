package com.example.data.api

import com.example.data.BuildConfig
import com.example.data.remote.model.BranchesResponseDto
import com.example.data.remote.model.DummyUsersResponseDto
import com.example.data.remote.model.ServiceDto
import com.example.data.remote.model.StaffDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class KtorWebServices @Inject constructor(
    private val client: HttpClient
) : WebServices {
    private val baseUrl = BuildConfig.API_BASE_URL_BRANCHES

    override suspend fun getServicios(): List<ServiceDto> =
        client
            .get("$baseUrl/servicios")
            .body()

    override suspend fun getSucursales(): BranchesResponseDto =
        client
            .get("$baseUrl/Skeduly/Sucursales.json")
            .body()

    override suspend fun getStaff(): List<StaffDto> =
        client
            .get("$baseUrl/staffs")
            .body()

    override suspend fun getStaffUsers(url: String): DummyUsersResponseDto =
        client
            .get(url)
            .body()
}
