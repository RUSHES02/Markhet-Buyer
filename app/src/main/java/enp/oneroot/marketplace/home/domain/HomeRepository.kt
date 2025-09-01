package enp.oneroot.marketplace.home.domain

import enp.oneroot.marketplace.core.domain.modal.Buyer
import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import enp.oneroot.marketplace.home.domain.modal.Crop
import kotlinx.coroutines.flow.Flow

/**
 * Interface for the home module repository
 */
interface HomeRepository {
	suspend fun getCropList(page: Int, limit: Int): Result<List<Crop>, NetworkError>
	suspend fun getBuyerDetails(userId: String): Flow<Buyer>
	suspend fun getCropById(id: String): Result<Crop, NetworkError>
}