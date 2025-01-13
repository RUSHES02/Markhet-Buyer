package com.example.markhetbuyerclient.priceControl.data.remote.mapper

import com.example.markhetbuyerclient.core.presentation.utils.getCropType
import com.example.markhetbuyerclient.priceControl.data.remote.dto.CreateDailyPriceDto
import com.example.markhetbuyerclient.priceControl.data.remote.dto.GetDailyPriceDto
import com.example.markhetbuyerclient.priceControl.data.remote.dto.PriceDto
import com.example.markhetbuyerclient.priceControl.data.remote.dto.UpdatePriceDto
import com.example.markhetbuyerclient.priceControl.domain.modal.Price
import com.example.markhetbuyerclient.priceControl.domain.modal.PriceList
import com.example.markhetbuyerclient.priceControl.domain.modal.PriceUpdate

fun CreateDailyPriceDto.toPriceUpdate(): PriceUpdate {
	return PriceUpdate(
		message = message,
		status = status,
		price = data.toPrice()
	)
}

fun GetDailyPriceDto.toPriceList(): PriceList {
	return PriceList(
		priceList = data.map { it.toPrice() },
		message = message,
		status = status
	)
}

fun UpdatePriceDto.toPriceUpdate(): PriceUpdate {
	return PriceUpdate(
		message = message,
		status = status,
		price = data.toPrice()
	)
}

fun PriceDto.toPrice(): Price {
	return Price(
		cropType = getCropType(cropName),
		cropVariety = cropVariety,
		id = id,
		price = price
	)
}