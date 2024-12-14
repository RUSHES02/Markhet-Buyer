package com.example.markhetbuyerclient.authentication.domain.modal

data class PincodeInfo(
	val district: String,
	val taluk: String,
	val state: String,
	val pincode: String,
	val village: String
)