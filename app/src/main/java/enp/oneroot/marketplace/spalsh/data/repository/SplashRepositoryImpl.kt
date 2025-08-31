package enp.oneroot.marketplace.spalsh.data.repository

import enp.oneroot.marketplace.core.data.local.CropTypeManager
import enp.oneroot.marketplace.core.data.local.LastSessionManager
import enp.oneroot.marketplace.core.data.local.TokenManager
import enp.oneroot.marketplace.core.data.local.dao.BuyerDao
import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import enp.oneroot.marketplace.priceControl.data.local.dao.PriceDao
import enp.oneroot.marketplace.priceControl.domain.PriceRepository
import enp.oneroot.marketplace.spalsh.data.networking.SplashDataSource
import enp.oneroot.marketplace.spalsh.domain.SplashRepository

class SplashRepositoryImpl(
	private val splashDataSource: SplashDataSource,
	private val tokenManager: TokenManager,
	private val cropTypeManager: CropTypeManager,
	private val lastSessionManager: LastSessionManager,
	private val priceDao: PriceDao,
	private val buyerDao: BuyerDao
): SplashRepository {
	override suspend fun verifyToken(): Result<Unit, NetworkError> {
		val response = splashDataSource.verifyToken()
		return response
	}
	
	override suspend fun clearStorage() {
		tokenManager.clearToken()
		cropTypeManager.clearCropType()
		lastSessionManager.clearLastSession()
		priceDao.deleteAllPrice()
		buyerDao.deleteBuyer()
	}

	override suspend fun userActivity(userId: String): Result<Unit, NetworkError> {
		val response = splashDataSource.userActivity(userId)
		return response
	}
}