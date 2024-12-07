package com.example.markhetbuyerclient.authentication.domain.modal

data class RefreshToken(
	val accessToken: String,
	val refreshToken: String
)