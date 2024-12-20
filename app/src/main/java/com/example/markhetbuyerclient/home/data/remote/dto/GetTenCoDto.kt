package com.example.markhetbuyerclient.home.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class GetTenCoDto(
	val data: TenderCoconutDto,
	val message: String? = null,
	val status: Int
)