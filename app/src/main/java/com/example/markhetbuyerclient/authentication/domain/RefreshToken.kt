package com.example.markhetbuyerclient.authentication.domain

data class RefreshToken(
	val accessToken: String,
	val refreshToken: String
)