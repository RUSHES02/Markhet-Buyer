package com.example.markhetbuyerclient.calls.domain.modal

import com.example.markhetbuyerclient.priceControl.data.remote.dto.PriceDto

data class Caller(
	val createdAt: String = "",
	val dailyPrices: List<PriceDto> = emptyList<PriceDto>(),
	val id: String = "",
	val identity: String = "",
	val name: String? = null,
	val village: String = ""
)