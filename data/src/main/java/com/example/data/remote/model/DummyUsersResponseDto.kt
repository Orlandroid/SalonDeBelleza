package com.example.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DummyUsersResponseDto(
    @SerialName("limit")
    val limit: Int = 0,
    @SerialName("skip")
    val skip: Int = 0,
    @SerialName("total")
    val total: Int = 0,
    @SerialName("users")
    val users: List<UserDto> = emptyList()
)

@Serializable
data class AddressDto(
    @SerialName("address")
    val address: String = "",
    @SerialName("city")
    val city: String = "",
    @SerialName("coordinates")
    val coordinates: CoordinatesDto = CoordinatesDto(),
    @SerialName("postalCode")
    val postalCode: String = "",
    @SerialName("state")
    val state: String = ""
)

@Serializable
data class BankDto(
    @SerialName("cardExpire")
    val cardExpire: String = "",
    @SerialName("cardNumber")
    val cardNumber: String = "",
    @SerialName("cardType")
    val cardType: String = "",
    @SerialName("currency")
    val currency: String = "",
    @SerialName("iban")
    val iban: String = ""
)

@Serializable
data class HairDto(
    @SerialName("color")
    val color: String = "",
    @SerialName("type")
    val type: String = ""
)

@Serializable
data class UserDto(
    @SerialName("address")
    val address: AddressDto = AddressDto(),
    @SerialName("age")
    val age: Int = 0,
    @SerialName("bank")
    val bank: BankDto = BankDto(),
    @SerialName("birthDate")
    val birthDate: String = "",
    @SerialName("bloodGroup")
    val bloodGroup: String = "",
    @SerialName("company")
    val company: CompanyDto = CompanyDto(),
    @SerialName("domain")
    val domain: String = "",
    @SerialName("ein")
    val ein: String = "",
    @SerialName("email")
    val email: String = "",
    @SerialName("eyeColor")
    val eyeColor: String = "",
    @SerialName("firstName")
    val firstName: String = "",
    @SerialName("gender")
    val gender: String = "",
    @SerialName("hair")
    val hair: HairDto = HairDto(),
    @SerialName("height")
    val height: String = "",
    @SerialName("id")
    val id: Int = 0,
    @SerialName("image")
    val image: String = "",
    @SerialName("ip")
    val ip: String = "",
    @SerialName("lastName")
    val lastName: String = "",
    @SerialName("macAddress")
    val macAddress: String = "",
    @SerialName("maidenName")
    val maidenName: String = "",
    @SerialName("password")
    val password: String = "",
    @SerialName("phone")
    val phone: String = "",
    @SerialName("ssn")
    val ssn: String = "",
    @SerialName("university")
    val university: String = "",
    @SerialName("userAgent")
    val userAgent: String = "",
    @SerialName("username")
    val username: String = "",
    @SerialName("weight")
    val weight: Double = 0.0
)

@Serializable
data class CoordinatesDto(
    @SerialName("lat")
    val lat: Double = 0.0,
    @SerialName("lng")
    val lng: Double = 0.0
)

@Serializable
data class CompanyDto(
    @SerialName("address")
    val address: AddressDto = AddressDto(),
    @SerialName("department")
    val department: String = "",
    @SerialName("name")
    val name: String = "",
    @SerialName("title")
    val title: String = ""
)
