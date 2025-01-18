package enp.oneroot.marketplace.spalsh.data.repository

import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import enp.oneroot.marketplace.spalsh.data.networking.SplashDataSource
import enp.oneroot.marketplace.spalsh.domain.SplashRepository

class SplashRepositoryImpl(
	private val splashDataSource: SplashDataSource
): SplashRepository {
	override suspend fun verifyToken(): Result<Unit, NetworkError> {
		val response = splashDataSource.verifyToken()
		return response
	}
}