package com.example.markhetbuyerclient.priceControl.domain.modal

data class PriceList(
	val priceList: List<Price>,
	val message: String,
	val status: Int
)
