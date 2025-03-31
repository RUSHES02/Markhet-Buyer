package enp.oneroot.marketplace.marketPrices.data.remote.mapper

import enp.oneroot.marketplace.core.presentation.utils.getCropType
import enp.oneroot.marketplace.marketPrices.data.remote.dto.MarketDto
import enp.oneroot.marketplace.marketPrices.data.remote.dto.MarketPriceDto
import enp.oneroot.marketplace.marketPrices.domain.modals.Market
import enp.oneroot.marketplace.marketPrices.domain.modals.MarketPrice

fun MarketDto.toMarket(): Market {
	return Market(
		createdAt = createdAt,
		cropNames = cropNames ?: emptyList(),
		district = district ?: "",
		id = id ?: "",
		marketPrices = marketPrices?.map { it.toMarketPrice() } ?: emptyList<MarketPrice>(),
		name = name ?: "",
		pincode = pincode ?: "",
		taluk = taluk ?: "",
		updatedAt = updatedAt
	)
}

fun MarketPriceDto.toMarketPrice(): MarketPrice {
	return MarketPrice(
		createdAt = createdAt,
		cropType = getCropType(cropName?: ""),
		cropVariety = cropVariety ?: "",
		id = id ?: "",
		price = price ?: 0.0f,
		updatedAt = updatedAt
	)
}