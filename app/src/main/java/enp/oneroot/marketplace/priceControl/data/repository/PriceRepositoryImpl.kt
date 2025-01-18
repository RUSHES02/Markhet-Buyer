package enp.oneroot.marketplace.priceControl.data.repository

import androidx.appcompat.app.AppCompatDelegate
import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import enp.oneroot.marketplace.core.presentation.utils.NetworkMonitor
import enp.oneroot.marketplace.priceControl.data.local.dao.PriceDao
import enp.oneroot.marketplace.priceControl.data.local.mapper.toPrice
import enp.oneroot.marketplace.priceControl.data.local.mapper.toPriceEntity
import enp.oneroot.marketplace.priceControl.data.remote.networking.PriceDataSource
import enp.oneroot.marketplace.priceControl.data.remote.request.CreateDailyPriceRequest
import enp.oneroot.marketplace.priceControl.data.remote.request.UpdatePriceRequest
import enp.oneroot.marketplace.priceControl.domain.PriceRepository
import enp.oneroot.marketplace.priceControl.domain.modal.Price
import enp.oneroot.marketplace.priceControl.domain.modal.PriceList
import enp.oneroot.marketplace.priceControl.domain.modal.PriceUpdate
import kotlinx.coroutines.flow.first

class PriceRepositoryImpl(
	private val priceDataSource: PriceDataSource,
	private val priceDao: PriceDao,
	private val networkMonitor: NetworkMonitor
): PriceRepository {
	
	override suspend fun createDailyPrice(
		cropName: String,
		cropVariety: String,
		price: Double,
	): Result<PriceUpdate, NetworkError> {
		val response = priceDataSource.createDailyPrice(
			CreateDailyPriceRequest(
				cropName = cropName,
				cropVariety = cropVariety,
				price = price
			)
		)
		
		when(response){
			is Result.Error -> {
			}
			is Result.Success -> {
				upsertPriceLocal(response.data.price)
			}
		}
		
		return response
	}
	
	override suspend fun getDailyPrice(): Result<List<Price>, NetworkError> {
		val language = AppCompatDelegate.getApplicationLocales().toLanguageTags()
		val isConnected = networkMonitor.isConnected.first()
		return if (isConnected) {
			val response = priceDataSource.getDailyPrice(language = language)
			when (response) {
				is Result.Success -> {
					response.data.priceList.forEach {price ->
						upsertPriceLocal(price)
					}
					Result.Success(response.data.priceList)
				}
				is Result.Error -> {
					getDailyPriceFromLocal()
				}
			}
		} else {
			getDailyPriceFromLocal()
		}
	}
	
	
	override suspend fun getDailyPriceFromLocal(): Result<List<Price>, NetworkError> {
		val priceList = priceDao.getAllPrice()?.map { it.toPrice() } ?: emptyList()
		
		return if (priceList.isNotEmpty()) {
			Result.Success(
				priceList
			)
		} else {
			Result.Error(NetworkError.UnknownError)
		}
	}
	
	override suspend fun getPriceByVariety(variety: String): Price? {
		return priceDao.getPriceByVariety(variety)?.toPrice()
	}
	
	override suspend fun updatePrice(
		id: String,
		price: Double,
	): Result<PriceUpdate, NetworkError> {
		val response = priceDataSource.updatePrice(
			id = id,
			request = UpdatePriceRequest(
				price = price
			)
		)
		
		when(response){
			is Result.Error -> {
			}
			is Result.Success -> {
				upsertPriceLocal(response.data.price)
			}
		}
		return response
	}
	
	override suspend fun upsertPriceLocal(price: Price) {
		priceDao.upsertPrice(price.toPriceEntity())
	}
}