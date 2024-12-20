package com.example.markhetbuyerclient.home.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class GetTenCoListDto(
    val data: List<TenderCoconutDto> = emptyList<TenderCoconutDto>(),
    val message: String? = null,
    val status: Int
)