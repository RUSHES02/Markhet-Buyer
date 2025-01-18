package enp.oneroot.marketplace.priceControl.data.remote.networking

import enp.oneroot.marketplace.core.data.networking.constructUrl
import enp.oneroot.marketplace.core.data.networking.safeCall
import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import enp.oneroot.marketplace.core.domain.util.map
import enp.oneroot.marketplace.priceControl.data.remote.dto.CreateDailyPriceDto
import enp.oneroot.marketplace.priceControl.data.remote.dto.GetDailyPriceDto
import enp.oneroot.marketplace.priceControl.data.remote.dto.UpdatePriceDto
import enp.oneroot.marketplace.priceControl.data.remote.mapper.toPriceList
import enp.oneroot.marketplace.priceControl.data.remote.mapper.toPriceUpdate
import enp.oneroot.marketplace.priceControl.data.remote.request.CreateDailyPriceRequest
import enp.oneroot.marketplace.priceControl.data.remote.request.UpdatePriceRequest
import enp.oneroot.marketplace.priceControl.domain.modal.PriceList
import enp.oneroot.marketplace.priceControl.domain.modal.PriceUpdate
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.parameters

class PriceDataSource(
	private val httpClient: HttpClient
) {
	val TAG = "PriceCtrlDataSource"
	
	suspend fun createDailyPrice(request: CreateDailyPriceRequest): Result<PriceUpdate, NetworkError>{
		return safeCall<CreateDailyPriceDto> {
			httpClient.post(
				urlString = constructUrl("/daily-prices")
			){
				setBody(request)
			}
		}.map { it.toPriceUpdate() }
	}
	
	suspend fun getDailyPrice(language: String): Result<PriceList, NetworkError>{
		return safeCall<GetDailyPriceDto> {
			httpClient.get(
				urlString = constructUrl("/daily-prices")
			){
				headers{
					append("Accept-Language", language)
				}
			}
		}.map { it.toPriceList() }
	}
	
	suspend fun updatePrice(id: String,request: UpdatePriceRequest): Result<PriceUpdate, NetworkError>{
		return safeCall<UpdatePriceDto> {
			httpClient.patch(
				urlString = constructUrl("/daily-prices/${id}"),
			){
				url {
						parameters.append("id", id)
				}
				setBody(request)
			}
		}.map { it.toPriceUpdate() }
	}
}