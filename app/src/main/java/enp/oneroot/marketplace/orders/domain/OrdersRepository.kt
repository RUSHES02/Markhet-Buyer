package enp.oneroot.marketplace.orders.domain

import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import enp.oneroot.marketplace.orders.domain.modal.PurchaseOrder

interface OrdersRepository {

    suspend fun getPoList(cropTypes: CropTypes): Result<List<PurchaseOrder>, NetworkError>

    suspend fun getPo(id: String): Result<PurchaseOrder, NetworkError>

    suspend fun addInterest(poId: String, quantity: Int, commitDate: String): Result<Unit, NetworkError>
}