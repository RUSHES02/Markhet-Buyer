package com.example.markhetbuyerclient.profile.domain

import com.example.markhetbuyerclient.authentication.domain.modal.Auth
import com.example.markhetbuyerclient.core.domain.modal.Buyer
import com.example.markhetbuyerclient.core.domain.util.NetworkError
import com.example.markhetbuyerclient.core.domain.util.Result
import kotlinx.coroutines.flow.Flow

interface ProfileRepository {
	suspend fun updateMobileNumber(mobileNumber: String): Result<Auth, NetworkError>
	
	suspend fun updatePrice(price: Double): Result<Auth, NetworkError>
	
	suspend fun updateLanguage(language: String): Result<Auth, NetworkError>
	
	suspend fun getBuyerDetails(): Flow<Buyer>
}