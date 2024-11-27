package com.example.markhetbuyerclient.core.data.repository

import com.example.markhetbuyerclient.authentication.data.remote.dto.FarmerDto
import com.example.markhetbuyerclient.authentication.data.remote.dto.RefreshTokenDto
import com.example.markhetbuyerclient.authentication.data.remote.request.RefreshTokenRequest
import com.example.markhetbuyerclient.authentication.data.remote.request.UpdateFcmTokenRequest
import com.example.markhetbuyerclient.core.data.networking.CoreDataSource
import com.example.markhetbuyerclient.core.domain.CoreRepository
import com.example.markhetbuyerclient.core.domain.util.NetworkError
import com.example.markhetbuyerclient.core.domain.util.Result

class CoreRepositoryImpl(
	private val coreDataSource: CoreDataSource
): CoreRepository {
	override suspend fun refreshToken(
		refreshToken: String,
		accessToken: String,
	): Result<RefreshTokenDto, NetworkError> {
		val response = coreDataSource.refreshAccessToken(
			RefreshTokenRequest(
				refreshToken = refreshToken,
//				accessToken = accessToken
			)
		)
		
		return response
	}
	
	override suspend fun updateFcmToken(
		deviceId: String?,
		fcmToken: String,
		userId: String,
	): Result<FarmerDto, NetworkError> {
		val response = coreDataSource.updateFcmToken(
			request = UpdateFcmTokenRequest(
				fcmToken = fcmToken
			),
			userId = userId
		)
		
		return response
	}
}