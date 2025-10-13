package enp.oneroot.marketplace.home.domain

import enp.oneroot.marketplace.core.domain.CropTypes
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
	suspend fun getBuyerDetails(): Result<Buyer, NetworkError>
	suspend fun updateBuyer(userId: String): Result<Buyer, NetworkError>
	suspend fun getCropById(id: String, cropType: CropTypes): Result<Crop, NetworkError>
	suspend fun updateCrops(crops: List<String>, userId: String): Result<Unit, NetworkError>
}