package com.example.markhetbuyerclient.authentication.data.remote.request

import kotlinx.serialization.Serializable

@Serializable
data class LoginRequest(
    val mobileNumber: String,
    val otp: String,
    val deviceId: String
)