package enp.oneroot.marketplace.spalsh.domain

import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result

interface SplashRepository {
	suspend fun verifyToken(): Result<Unit, NetworkError>
	suspend fun clearStorage()

	suspend fun userActivity(userId: String): Result<Unit, NetworkError>
}