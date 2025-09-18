package enp.oneroot.marketplace.orders.data.remote.networking

import enp.oneroot.marketplace.core.data.networking.constructUrl
import enp.oneroot.marketplace.core.data.networking.safeCall
import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import enp.oneroot.marketplace.core.domain.util.map
import enp.oneroot.marketplace.orders.data.remote.dto.GetPoDto
import enp.oneroot.marketplace.orders.data.remote.dto.GetPoListDto
import enp.oneroot.marketplace.orders.data.remote.mapper.toPurchaseOrder
import enp.oneroot.marketplace.orders.data.remote.request.AddInterestRequest
import enp.oneroot.marketplace.orders.domain.modal.PurchaseOrder
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.setBody

class OrdersDataSource(
    private val httpClient: HttpClient
) {
    suspend fun getPoList(cropName: String): Result<List<PurchaseOrder>, NetworkError> {
        return safeCall<GetPoListDto> {
            httpClient.get(
                urlString = constructUrl("/po")
            ){
                parameter("cropname", cropName)
            }
        }.map {
            it.data.map { it.toPurchaseOrder() }
        }
    }

    suspend fun getPurchaseOrder(id: String): Result<PurchaseOrder, NetworkError> {
        return safeCall<GetPoDto> {
            httpClient.get(
                urlString = constructUrl("/po/${id}")
            ){
            }
        }.map { it.data.toPurchaseOrder() }
    }

    suspend fun addInterest(request: AddInterestRequest): Result<Unit, NetworkError> {
        return safeCall<Unit> {
            httpClient.post(
                urlString = constructUrl("/po/interest")
            ){
                setBody(request)
            }
        }
    }
}