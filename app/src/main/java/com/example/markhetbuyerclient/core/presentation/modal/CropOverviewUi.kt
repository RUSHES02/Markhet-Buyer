package com.example.markhetbuyerclient.core.presentation.modal

data class CropOverviewUi(
	val name: String,
	val isFarmerVerified: Boolean = false,
	val qty: String,
	val subHeading: List<String> = emptyList<String>(),
	val village: String = "",
	val distance: String = "",
	val info: List<String>? = emptyList<String>(),
	val cropId: String
)