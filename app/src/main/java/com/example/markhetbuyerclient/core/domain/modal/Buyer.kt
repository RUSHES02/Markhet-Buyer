package com.example.markhetbuyerclient.core.domain.modal

data class Buyer(
	val id: String? = "",
	val isVerified: Boolean = false,
	val language: String? = "",
	val mobileNumber: String? = "",
	val name: String? = "",
	val pincode: String? = "",
	val taluk: String? = "",
	val village: String? = "",
	val district: String?= "",
	val crops: String? = "",
)