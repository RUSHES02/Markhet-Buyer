package com.example.markhetbuyerclient.authentication.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class PinCodeResponseDto(
    val Message: String,
    val PostOffice: List<PostOfficeDto>,
    val Status: String
)