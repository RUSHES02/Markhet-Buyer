package com.example.markhetbuyerclient.authentication.data.remote.request

import kotlinx.serialization.Serializable

@Serializable
data class RefreshTokenRequest(
	val refreshToken: String
)