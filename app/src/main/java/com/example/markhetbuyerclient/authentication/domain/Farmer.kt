package com.example.markhetbuyerclient.authentication.domain

data class Farmer(
//	val deviceId: String,
//	val fcmToken: String,
	val id: String? = "",
	val identity: String? = "",
	val isVerified: Boolean? = false,
	val language: String? = "",
	val mobileNumber: String? = "",
	val name: String? = "",
	val pincode: String? = "",
	val taluk: String? = "",
	val village: String? = "",
	val district: String?= "",
	val crops: List<String> = emptyList<String>(),
)