package enp.oneroot.marketplace.spalsh.data.networking

import enp.oneroot.marketplace.core.data.networking.constructUrl
import enp.oneroot.marketplace.core.data.networking.safeCall
import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import io.ktor.client.HttpClient
import io.ktor.client.request.post

class SplashDataSource(
	private val httpClient: HttpClient,
) {
	private val TAG = "Splash Data Source"
	
	suspend fun verifyToken(): Result<Unit, NetworkError> {
		return safeCall {
			httpClient.post(
				urlString = constructUrl("/auth/verify-token")
			)
		}
	}
}