package com.example.markhetbuyerclient.authentication.presentation.modals

data class OnBoardingUser(
	val deviceId: String = "",
	val district: String = "",
	val fcmToken: String = "",
	val identity: String = "",
	val language: String = "",
	val mobileNumber: String = "",
	val name: String = "",
	val otp: String = "",
	val taluk: String = "",
	val village: String = "",
	val pincode: String = "",
	val crops: List<String> = emptyList<String>()
)
