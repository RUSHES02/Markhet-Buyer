package com.example.markhetbuyerclient.core.domain.modal

import com.example.markhetbuyerclient.core.domain.CropTypes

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
	val crops: CropTypes = CropTypes.TENDER_COCONUT,
)