package enp.oneroot.marketplace.profile.data.remote.networking

import enp.oneroot.marketplace.core.data.networking.constructUrl
import enp.oneroot.marketplace.core.data.networking.safeCall
import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import enp.oneroot.marketplace.core.domain.util.map
import enp.oneroot.marketplace.profile.data.remote.dto.UpdateUserDto
import enp.oneroot.marketplace.profile.data.remote.mapper.toUpdateUser
import enp.oneroot.marketplace.profile.data.remote.request.LogoutUserRequest
import enp.oneroot.marketplace.profile.domain.modal.UpdateUser
import io.ktor.client.HttpClient
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.setBody

class ProfileDataSource(
	private val httpClient: HttpClient
) {
	suspend fun updatePhoneNumber(mobileNumber: String, id: String): Result<UpdateUser, NetworkError> {
		return safeCall<UpdateUserDto> {
			httpClient.patch(
				urlString = constructUrl("/users/${id}")
			){
				setBody(
					mapOf("mobileNumber" to mobileNumber)
				)
			}
		}.map { it.toUpdateUser() }
	}
	
	suspend fun updatePrice(price: Double, id: String): Result<UpdateUser, NetworkError> {
		return safeCall<UpdateUserDto> {
			httpClient.patch(
				urlString = constructUrl("/users/${id}")
			){
				setBody(
					mapOf("price" to price)
				)
			}
		}.map { it.toUpdateUser() }
	}
	
	suspend fun updateLanguage(language: String, id: String): Result<UpdateUser, NetworkError> {
		return safeCall<UpdateUserDto> {
			httpClient.patch(
				urlString = constructUrl("/users/${id}")
			){
				setBody(
					mapOf("language" to language)
				)
			}
		}.map { it.toUpdateUser() }
	}
	
	suspend fun updateCrop(crop: List<String>, id: String): Result<UpdateUser, NetworkError> {
		return safeCall<UpdateUserDto> {
			httpClient.patch(
				urlString = constructUrl("/users/${id}")
			){
				setBody(
					mapOf("cropNames" to crop)
				)
			}
		}.map { it.toUpdateUser() }
	}
	
	suspend fun logoutUser(request: LogoutUserRequest): Result<Unit, NetworkError> {
		return safeCall {
			httpClient.post(
				urlString = constructUrl("/auth/logout")
			){
				setBody(request)
			}
		}
	}
}