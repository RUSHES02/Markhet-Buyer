package enp.oneroot.marketplace.profile.data.repository

import enp.oneroot.marketplace.core.data.local.dao.BuyerDao
import enp.oneroot.marketplace.core.data.local.entity.BuyerEntity
import enp.oneroot.marketplace.core.data.local.mapper.toBuyer
import enp.oneroot.marketplace.core.domain.modal.Buyer
import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import enp.oneroot.marketplace.profile.data.remote.networking.ProfileDataSource
import enp.oneroot.marketplace.profile.data.remote.request.LogoutUserRequest
import enp.oneroot.marketplace.profile.domain.ProfileRepository
import enp.oneroot.marketplace.profile.domain.modal.UpdateUser
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

class ProfileRepositoryImpl(
	private val profileDataSource: ProfileDataSource,
	private val buyerDao: BuyerDao
): ProfileRepository  {
	override suspend fun updateMobileNumber(mobileNumber: String): Result<UpdateUser, NetworkError> {
		var buyerEntity = getBuyerEntity().first()
		buyerEntity = buyerEntity.copy(mobileNumber = mobileNumber)
		buyerDao.updateBuyer(buyerEntity)
		val response = profileDataSource.updatePhoneNumber(mobileNumber, buyerEntity.id)
		return response
	}
	
	override suspend fun updateCrop(crop: String): Result<UpdateUser, NetworkError> {
		var buyerEntity = getBuyerEntity().first()
		buyerEntity = buyerEntity.copy(crops = buyerEntity.crops.plus(crop))
		buyerDao.updateBuyer(buyerEntity)
		val response = profileDataSource.updateCrop(listOf(crop), buyerEntity.id)
		return response
	}
	
	override suspend fun updatePrice(price: Double): Result<UpdateUser, NetworkError> {
		var buyerEntity = getBuyerEntity().first()
		buyerDao.updateBuyer(buyerEntity)
		val response = profileDataSource.updatePrice(price, buyerEntity.id)
		return response
	}
	
	override suspend fun updateLanguage(language: String): Result<UpdateUser, NetworkError> {
		var buyerEntity = getBuyerEntity().first()
		buyerEntity = buyerEntity.copy(language = language)
		buyerDao.updateBuyer(buyerEntity)
		val response = profileDataSource.updateLanguage(language, buyerEntity.id)
		return response
	}
	
	override suspend fun getBuyerDetails(): Buyer {
		return buyerDao.getBuyerDetails().first().toBuyer()
	}
	
	override suspend fun logoutUser(deviceId: String, userId: String): Result<Unit, NetworkError> {
		return profileDataSource.logoutUser(
			LogoutUserRequest(
				deviceId = deviceId,
				userId = userId
			)
		)
	}
	
	fun getBuyerEntity(): Flow<BuyerEntity>{
		return buyerDao.getBuyerDetails()
	}
}