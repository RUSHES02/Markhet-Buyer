package com.example.markhetbuyerclient.profile.data.repository

import com.example.markhetbuyerclient.authentication.domain.modal.Auth
import com.example.markhetbuyerclient.core.data.local.dao.BuyerDao
import com.example.markhetbuyerclient.core.data.local.entity.BuyerEntity
import com.example.markhetbuyerclient.core.data.local.mapper.toBuyer
import com.example.markhetbuyerclient.core.domain.modal.Buyer
import com.example.markhetbuyerclient.core.domain.util.NetworkError
import com.example.markhetbuyerclient.core.domain.util.Result
import com.example.markhetbuyerclient.profile.data.remote.networking.ProfileDataSource
import com.example.markhetbuyerclient.profile.data.remote.request.LogoutUserRequest
import com.example.markhetbuyerclient.profile.domain.ProfileRepository
import com.example.markhetbuyerclient.profile.domain.modal.UpdateUser
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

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
	
	override suspend fun updatePrice(price: Double): Result<UpdateUser, NetworkError> {
		var buyerEntity = getBuyerEntity().first()
//		buyerEntity = buyerEntity.copy(price = mobileNumber)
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
	
	override suspend fun getBuyerDetails(): Flow<Buyer> {
		return buyerDao.getBuyerDetails().map { it.toBuyer() }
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