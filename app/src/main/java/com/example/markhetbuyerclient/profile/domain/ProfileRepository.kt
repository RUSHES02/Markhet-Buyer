package com.example.markhetbuyerclient.profile.domain

import com.example.markhetbuyerclient.core.domain.modal.Buyer
import com.example.markhetbuyerclient.core.domain.util.NetworkError
import com.example.markhetbuyerclient.core.domain.util.Result
import com.example.markhetbuyerclient.profile.domain.modal.UpdateUser
import kotlinx.coroutines.flow.Flow

interface ProfileRepository {
	suspend fun updateMobileNumber(mobileNumber: String): Result<UpdateUser, NetworkError>
	
	suspend fun updatePrice(price: Double): Result<UpdateUser, NetworkError>
	
	suspend fun updateLanguage(language: String): Result<UpdateUser, NetworkError>
	
	suspend fun getBuyerDetails(): Flow<Buyer>
	
	suspend fun logoutUser(deviceId: String, userId: String): Result<Unit, NetworkError>
}