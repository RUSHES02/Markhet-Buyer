package com.example.markhetbuyerclient.authentication.domain.modal

data class BuyerLocation(
	val district: String,
	val taluk: String,
	val state: String,
	val pincode: String
)
