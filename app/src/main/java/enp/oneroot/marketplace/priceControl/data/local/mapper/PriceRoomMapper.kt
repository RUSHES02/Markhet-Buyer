package enp.oneroot.marketplace.priceControl.data.local.mapper

import enp.oneroot.marketplace.core.presentation.utils.getCropName
import enp.oneroot.marketplace.core.presentation.utils.getCropType
import enp.oneroot.marketplace.priceControl.data.local.entity.PriceEntity
import enp.oneroot.marketplace.priceControl.domain.modal.Price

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