package enp.oneroot.marketplace.orders.data.repository

import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import enp.oneroot.marketplace.core.presentation.utils.getCropName
import enp.oneroot.marketplace.orders.data.remote.networking.OrdersDataSource
import enp.oneroot.marketplace.orders.data.remote.request.AddInterestRequest
import enp.oneroot.marketplace.orders.domain.OrdersRepository
import enp.oneroot.marketplace.orders.domain.modal.PurchaseOrder

class OrdersRepositoryImpl(
    private val ordersDataSource: OrdersDataSource
): OrdersRepository {
    override suspend fun getPoList(cropTypes: CropTypes): Result<List<PurchaseOrder>, NetworkError> {
        val result = ordersDataSource.getPoList(getCropName(cropTypes))
        return result
    }

    override suspend fun getPo(id: String): Result<PurchaseOrder, NetworkError> {
        val result = ordersDataSource.getPurchaseOrder(id)
        return result
    }

    override suspend fun addInterest(
        poId: String,
        quantity: Int,
        commitDate: String
    ): Result<Unit, NetworkError> {
        val result = ordersDataSource.addInterest(
            request = AddInterestRequest(
                poId = poId,
                quantity = quantity,
                commitDate = commitDate
            )
        )
        return result
    }
}