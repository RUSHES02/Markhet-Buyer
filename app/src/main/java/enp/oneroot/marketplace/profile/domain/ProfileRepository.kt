package enp.oneroot.marketplace.profile.domain

import enp.oneroot.marketplace.core.domain.modal.Buyer
import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import enp.oneroot.marketplace.profile.domain.modal.UpdateUser
import kotlinx.coroutines.flow.Flow

interface ProfileRepository {
	suspend fun updateMobileNumber(mobileNumber: String): Result<UpdateUser, NetworkError>
	suspend fun updatePrice(price: Double): Result<UpdateUser, NetworkError>
	suspend fun updateLanguage(language: String): Result<UpdateUser, NetworkError>
	suspend fun updateCrop(crop: String): Result<UpdateUser, NetworkError>
	suspend fun getBuyerDetails(): Buyer
	suspend fun logoutUser(deviceId: String, userId: String): Result<Unit, NetworkError>
}