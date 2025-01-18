package enp.oneroot.marketplace.core.data.networking

import enp.oneroot.marketplace.authentication.data.remote.dto.BuyerDto
import enp.oneroot.marketplace.authentication.data.remote.dto.RefreshTokenDto
import enp.oneroot.marketplace.authentication.data.remote.request.RefreshTokenRequest
import enp.oneroot.marketplace.authentication.data.remote.request.UpdateFcmTokenRequest
import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import io.ktor.client.HttpClient
import io.ktor.client.request.headers
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class CoreDataSource(
	private val httpClient: HttpClient
) {
	suspend fun refreshAccessToken(
		request: RefreshTokenRequest
	): Result<RefreshTokenDto, NetworkError> {
		return safeCall<RefreshTokenDto> {
			httpClient.post(
				urlString = constructUrl("/auth/refresh")
			) {
				setBody(request)
				contentType(ContentType.Application.Json)
			}
		}
	}
	
	suspend fun updateFcmToken(
		request: UpdateFcmTokenRequest,
		userId: String
	): Result<BuyerDto, NetworkError> {
		return safeCall<BuyerDto> {
			httpClient.patch(
				urlString = constructUrl("/user/${userId}/fcm-token")
			) {
				contentType(ContentType.Application.Json)
				setBody(request)
			}
		}
	}
}