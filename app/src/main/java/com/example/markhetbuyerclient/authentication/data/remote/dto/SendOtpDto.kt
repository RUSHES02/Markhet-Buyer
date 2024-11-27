package com.example.markhetbuyerclient.authentication.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class SendOtpDto(
	val message: String,
	val status: Int,
	val data: Details
)

@Serializable
data class Details(
	val details: String
)