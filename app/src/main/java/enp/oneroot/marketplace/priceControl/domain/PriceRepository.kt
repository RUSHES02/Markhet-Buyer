package enp.oneroot.marketplace.priceControl.domain

import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import enp.oneroot.marketplace.priceControl.domain.modal.Price
import enp.oneroot.marketplace.priceControl.domain.modal.PriceList
import enp.oneroot.marketplace.priceControl.domain.modal.PriceUpdate
import kotlinx.coroutines.flow.Flow

interface PriceRepository {
	suspend fun createDailyPrice(cropName: String, cropVariety: String, price: Double): Result<PriceUpdate, NetworkError>
	suspend fun getDailyPrice(): Result<List<Price>, NetworkError>
	suspend fun updatePrice(id: String, price: Double): Result<PriceUpdate, NetworkError>
	suspend fun upsertPriceLocal(price: Price)
	suspend fun getDailyPriceFromLocal(): Result<List<Price>, NetworkError>
	suspend fun getPriceByVariety(variety: String): Price?
}