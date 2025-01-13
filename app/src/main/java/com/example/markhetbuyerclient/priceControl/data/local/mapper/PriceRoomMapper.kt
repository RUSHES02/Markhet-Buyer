package com.example.markhetbuyerclient.priceControl.data.local.mapper

import com.example.markhetbuyerclient.core.presentation.utils.getCropName
import com.example.markhetbuyerclient.core.presentation.utils.getCropType
import com.example.markhetbuyerclient.priceControl.data.local.entity.PriceEntity
import com.example.markhetbuyerclient.priceControl.domain.modal.Price

fun Price.toPriceEntity(): PriceEntity{
	return PriceEntity(
		id = id,
		cropName = getCropName(cropType),
		cropVariety = cropVariety,
		price = price
	)
}

fun PriceEntity.toPrice(): Price {
	return Price(
		cropType = getCropType(cropName),
		cropVariety = cropVariety,
		id = id,
		price = price
	)
}