package com.example.markhetbuyerclient.priceControl.domain.modal

import com.example.markhetbuyerclient.core.domain.CropTypes

data class Price(
	val cropType: CropTypes,
	val cropVariety: String,
	val id: String = "",
	var price: Double = 0.0,
)
