package com.example.markhetbuyerclient.authentication.domain

data class Auth(
	val accessToken: String? = "",
	val message: String = "",
	val refreshToken: String? = "",
	val status: Int = 0,
	val farmer: Farmer = Farmer()
)
