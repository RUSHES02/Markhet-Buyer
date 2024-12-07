package com.example.markhetbuyerclient.authentication.domain.modal

import com.example.markhetbuyerclient.core.domain.modal.Buyer

data class Auth(
	val accessToken: String? = "",
	val message: String = "",
	val refreshToken: String? = "",
	val status: Int = 0,
	val buyer: Buyer = Buyer()
)
