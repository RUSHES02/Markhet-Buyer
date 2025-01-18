package enp.oneroot.marketplace.priceControl.data.remote.mapper

import enp.oneroot.marketplace.core.presentation.utils.getCropType
import enp.oneroot.marketplace.priceControl.data.remote.dto.CreateDailyPriceDto
import enp.oneroot.marketplace.priceControl.data.remote.dto.GetDailyPriceDto
import enp.oneroot.marketplace.priceControl.data.remote.dto.PriceDto
import enp.oneroot.marketplace.priceControl.data.remote.dto.UpdatePriceDto
import enp.oneroot.marketplace.priceControl.domain.modal.Price
import enp.oneroot.marketplace.priceControl.domain.modal.PriceList
import enp.oneroot.marketplace.priceControl.domain.modal.PriceUpdate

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