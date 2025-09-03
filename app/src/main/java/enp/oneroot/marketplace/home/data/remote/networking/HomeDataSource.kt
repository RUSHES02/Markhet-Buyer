package enp.oneroot.marketplace.home.data.remote.networking

import enp.oneroot.marketplace.authentication.data.remote.dto.BuyerDto
import enp.oneroot.marketplace.authentication.data.remote.mapper.toBuyer
import enp.oneroot.marketplace.core.data.networking.constructUrl
import enp.oneroot.marketplace.core.data.networking.cropJson
import enp.oneroot.marketplace.core.data.networking.safeCall
import enp.oneroot.marketplace.core.domain.modal.Buyer
import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import enp.oneroot.marketplace.core.domain.util.map
import enp.oneroot.marketplace.home.data.remote.dto.GetCropDto
import enp.oneroot.marketplace.home.data.remote.dto.GetCropsListDto
import enp.oneroot.marketplace.profile.data.remote.dto.UpdateUserDto
import enp.oneroot.marketplace.profile.data.remote.mapper.toUpdateUser
import enp.oneroot.marketplace.profile.domain.modal.UpdateUser
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.patch
import io.ktor.client.request.setBody

class HomeDataSource(
	private val httpClient: HttpClient
) {
	
	suspend fun getCropsList(
		crop: String,
		page: Int,
		limit: Int,
	): Result<GetCropsListDto, NetworkError> {
		return safeCall<String> {
			httpClient.get(
				urlString = constructUrl("/crops")
			){
				parameter("cropName", crop)
				parameter("page", page)
				parameter("limit", limit)
			}
		}.map {
			cropJson.decodeFromString(GetCropsListDto.serializer(), it)
		}
	}
	
	suspend fun getCropById(
		crop: String,
		id: String,
	): Result<GetCropDto, NetworkError> {
		return safeCall<String> {
			httpClient.get(
				urlString = constructUrl("/crops/$id")
			){
				parameter("cropName", crop)
			}
		}.map {
			cropJson.decodeFromString(GetCropDto.serializer(), it)
		}
	}

	suspend fun getBuyer(userId: String): Result<Buyer, NetworkError> {
		return safeCall<UpdateUserDto> {
			httpClient.get(
				urlString = constructUrl("/users/$userId")
			){

			}
		}.map {
			it.data.toBuyer()
		}
	}

	suspend fun updateCrop(crop: List<String>, id: String): Result<Buyer, NetworkError> {
		return safeCall<UpdateUserDto> {
			httpClient.patch(
				urlString = constructUrl("/users/${id}")
			){
				setBody(
					mapOf("cropNames" to crop)
				)
			}
		}.map { it.data.toBuyer() }
	}
}