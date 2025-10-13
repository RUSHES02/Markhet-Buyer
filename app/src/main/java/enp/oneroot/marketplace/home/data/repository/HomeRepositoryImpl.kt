package enp.oneroot.marketplace.home.data.repository

import android.util.Log
import enp.oneroot.marketplace.core.data.local.CropTypeManager
import enp.oneroot.marketplace.core.data.local.dao.BuyerDao
import enp.oneroot.marketplace.core.data.local.mapper.toBuyer
import enp.oneroot.marketplace.core.data.local.mapper.toBuyerEntity
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.domain.modal.Buyer
import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import enp.oneroot.marketplace.core.domain.util.map
import enp.oneroot.marketplace.core.domain.util.onSuccess
import enp.oneroot.marketplace.core.presentation.utils.getCropName
import enp.oneroot.marketplace.home.data.remote.dto.BananaDto
import enp.oneroot.marketplace.home.data.remote.dto.DryCoconutDto
import enp.oneroot.marketplace.home.data.remote.dto.MaizeDto
import enp.oneroot.marketplace.home.data.remote.dto.OtherCropDto
import enp.oneroot.marketplace.home.data.remote.dto.SunflowerDto
import enp.oneroot.marketplace.home.data.remote.dto.TenderCoconutDto
import enp.oneroot.marketplace.home.data.remote.dto.TurmericDto
import enp.oneroot.marketplace.home.data.remote.mapper.toBanana
import enp.oneroot.marketplace.home.data.remote.mapper.toDryCoconut
import enp.oneroot.marketplace.home.data.remote.mapper.toMaize
import enp.oneroot.marketplace.home.data.remote.mapper.toOtherCrop
import enp.oneroot.marketplace.home.data.remote.mapper.toSunflower
import enp.oneroot.marketplace.home.data.remote.mapper.toTenderCoconut
import enp.oneroot.marketplace.home.data.remote.mapper.toTurmeric
import enp.oneroot.marketplace.home.data.remote.networking.HomeDataSource
import enp.oneroot.marketplace.home.domain.HomeRepository
import enp.oneroot.marketplace.home.domain.modal.Crop
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

/**
 * Implementation of the [HomeRepository] interface.
 *
 * This class handles the data layer operations related to the home screen, such as fetching
 * crop lists, buyer details, and specific crop details. It interacts with a remote data source
 * ([HomeDataSource]), a local database ([BuyerDao]), and a crop type manager ([CropTypeManager]).
 *
 * @property homeDataSource The data source for fetching crop data from the network.
 * @property buyerDao The data access object for interacting with the local database for buyer information.
 * @property cropTypeManager The manager responsible for handling the current selected crop type.
 */
class HomeRepositoryImpl(
	private val homeDataSource: HomeDataSource,
	private val buyerDao: BuyerDao,
	private val cropTypeManager: CropTypeManager,
//	private val pager: Pager<Int, CropEntity>
): HomeRepository {
	
	/**
	 * Retrieves a paginated list of crops from the network.
	 *
	 * This function fetches a list of crops based on the currently selected crop type,
	 * handling pagination and data transformation from DTOs to domain models.
	 *
	 * @param page The page number to retrieve (starting from 1).
	 * @param limit The maximum number of crops to retrieve per page.
	 * @return A [Result] containing either:
	 *         - A [List] of [Crop] objects representing the retrieved crops, if the operation was successful.
	 *         - A [NetworkError] indicating the specific network-related error that occurred, if the operation failed.
	 *
	 * The function internally:
	 * 1. Determines the current crop type using [cropTypeManager.getCropType()].
	 * 2. Converts the crop type to a string representation suitable for the API request using [getCropName].
	 * 3. Calls the [homeDataSource.getCropsList] to fetch the crop data from the network.
	 * 4. Maps the network response, converting each [CropDto] (e.g., [TenderCoconutDto], [DryCoconutDto], etc.)
	 *    to its corresponding [Crop] domain object (e.g., [TenderCoconut], [DryCoconut], etc.) using their respective `toXxx()` mapping functions.
	 * 5. Filters out any DTOs that don't match a known crop type (resulting in `null` after the `when` expression).
	 * 6. Returns the result of the network operation wrapped in a [Result] object.
	 *
	 * @throws Any network exception that could occur during the data fetching process.
	 */
	override suspend fun getCropList(
		page: Int,
		limit: Int
	): Result<List<Crop>, NetworkError> {
		val cropType = cropTypeManager.getCropType()
		val response = homeDataSource
			.getCropsList(
				crop = getCropName(cropType),
				page = page,
				limit = limit,
			)
			.map{ response ->
				response.data.mapNotNull { cropDto ->
					when (cropDto) {
						is TenderCoconutDto -> cropDto.toTenderCoconut()
						is DryCoconutDto -> cropDto.toDryCoconut()
						is TurmericDto -> cropDto.toTurmeric()
						is BananaDto -> cropDto.toBanana()
						is MaizeDto -> cropDto.toMaize()
						is OtherCropDto -> cropDto.toOtherCrop()
						is SunflowerDto -> cropDto.toSunflower()
						else -> null
					}
				}
			}
		return response
	}
	
	/**
	 * Retrieves the details of a buyer from the data source.
	 *
	 * This function interacts with the [buyerDao] to retrieve the buyer data from the underlying
	 * data source (e.g., a database). The retrieved data, which is likely an entity
	 * representation, is then transformed into a [Buyer] domain object using the
	 * [toBuyer()] method.
	 *
	 * @return A [Flow] emitting the [Buyer] object.
	 * @throws NullPointerException If a null value is encountered during the entity to Buyer mapping.
	 *         This likely indicates a data integrity issue or an unexpected state in the data source.
	 *         The exception is re-thrown to propagate the error to the caller.
	 */
	override suspend fun getBuyerDetails(): Result<Buyer, NetworkError> {
        val buyer = buyerDao.getBuyerDetails().map { it.toBuyer() }.first()
        val buyerResult = homeDataSource.getBuyer(buyer.id)
        buyerResult.onSuccess { buyer ->
            Log.d("homeRepository", "UpdateBuyer: ${buyer.userPlan}")
            Log.d("homeRepository", "UpdateBuyerEntity: ${buyer.toBuyerEntity().userPlan}")
            buyerDao.updateBuyer(buyer.toBuyerEntity())
        }

        return buyerResult
//        return buyerDao.getBuyerDetails().map { entity ->
//			try {
//				entity.toBuyer()
//			} catch (e: NullPointerException) {
//				throw e
//			}
//		}
	}

	override suspend fun updateBuyer(userId: String): Result<Buyer, NetworkError> {
		val buyerResult = homeDataSource.getBuyer(userId)
		buyerResult.onSuccess {
			Log.d("homeRepository", "UpdateBuyer: 1")
			buyerDao.updateBuyer(it.toBuyerEntity())
		}
		return buyerResult
	}

	/**
	 * Retrieves a specific crop by its ID.
	 *
	 * This function fetches a crop's details from the data source based on the provided ID
	 * and the crop type selected in the app managed by [cropTypeManager].
	 * The retrieved data, which is a DTO (Data Transfer Object), is then transformed
	 * into the corresponding domain object (e.g., TenderCoconut, DryCoconut, Turmeric, Banana).
	 *
	 * @param id The unique identifier of the crop to retrieve.
	 * @return A [Result] object containing either:
	 *   - [Crop]: The retrieved crop object if successful. The specific subclass of [Crop] will be determined
	 *     by the data returned by the server (e.g., TenderCoconut, DryCoconut, etc.)
	 *   - [NetworkError]: An error object if the operation failed due to network issues or other errors.
	 *
	 * @throws Exception if any unexpected errors occur during the process. The exception is wrapped inside the [NetworkError]
	 */
	override suspend fun getCropById(id: String, cropType: CropTypes): Result<Crop, NetworkError> {
		val response = homeDataSource
			.getCropById(
				crop = getCropName(cropType),
				id = id,
			)
			.map { crop ->
				when (crop.data) {
					is TenderCoconutDto -> crop.data.toTenderCoconut()
					is DryCoconutDto -> crop.data.toDryCoconut()
					is TurmericDto -> crop.data.toTurmeric()
					is BananaDto -> crop.data.toBanana()
                    is MaizeDto -> crop.data.toMaize()
                    is OtherCropDto -> crop.data.toOtherCrop()
                    is SunflowerDto -> crop.data.toSunflower()
                }
			}
		return response
	}

	override suspend fun updateCrops(crops: List<String>, userId: String): Result<Unit, NetworkError> {
		val response = homeDataSource.updateCrop(crops, userId)
		return when (response){
            is Result.Error -> {
				Result.Error(NetworkError.UnknownError)
			}
            is Result.Success -> {
				buyerDao.updateBuyer(response.data.toBuyerEntity())
				Result.Success(Unit)
			}
        }
	}
}