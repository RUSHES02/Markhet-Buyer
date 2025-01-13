package com.example.markhetbuyerclient.home.presentation.state

import com.example.markhetbuyerclient.priceControl.domain.modal.Price

data class GetDailyPriceState(
	val loading: Boolean = false,
	val success: Boolean = false,
	val priceList: List<Price> = emptyList()
)
