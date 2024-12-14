package com.example.markhetbuyerclient.authentication.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class PinCodeResponseDto(
    val message: String,
    val data: List<PincodeDto>,
    val status: String
)