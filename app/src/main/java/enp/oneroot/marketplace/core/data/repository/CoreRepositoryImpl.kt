package enp.oneroot.marketplace.core.data.repository

import enp.oneroot.marketplace.authentication.data.remote.dto.BuyerDto
import enp.oneroot.marketplace.authentication.data.remote.dto.RefreshTokenDto
import enp.oneroot.marketplace.authentication.data.remote.request.RefreshTokenRequest
import enp.oneroot.marketplace.authentication.data.remote.request.UpdateFcmTokenRequest
import enp.oneroot.marketplace.core.data.local.dao.BuyerDao
import enp.oneroot.marketplace.core.data.local.mapper.toBuyer
import enp.oneroot.marketplace.core.data.networking.CoreDataSource
import enp.oneroot.marketplace.core.domain.CoreRepository
import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

class CoreRepositoryImpl(
	private val buyerDao: BuyerDao,
	private val coreDataSource: CoreDataSource
): CoreRepository {
	
	override suspend fun refreshToken(
		refreshToken: String,
		accessToken: String,
	): Result<RefreshTokenDto, NetworkError> {
		val response = coreDataSource.refreshAccessToken(
			RefreshTokenRequest(
				refreshToken = refreshToken,
			)
		)
		return response
	}

	override suspend fun updateFcmToken(
		deviceId: String?,
		fcmToken: String,
		userId: String,
	): Result<BuyerDto, NetworkError> {
		val buyer = buyerDao.getBuyerDetails().map { entity ->
			entity.toBuyer()
		}.first()
		
		val response = coreDataSource.updateFcmToken(
			request = UpdateFcmTokenRequest(
				fcmToken = fcmToken
			),
			userId = buyer.id ?: ""
		)
		return response
	}
}