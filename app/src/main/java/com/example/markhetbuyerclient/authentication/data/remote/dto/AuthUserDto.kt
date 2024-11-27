package com.example.markhetbuyerclient.authentication.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class AuthUserDto(
    val accessToken: String?,
    val refreshToken: String?,
    val user: FarmerDto?
)