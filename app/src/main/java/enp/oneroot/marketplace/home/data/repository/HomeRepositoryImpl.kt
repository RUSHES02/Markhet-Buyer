package enp.oneroot.marketplace.home.data.repository

import android.util.Log
import androidx.appcompat.app.AppCompatDelegate
import enp.oneroot.marketplace.core.data.local.CropTypeManager
import enp.oneroot.marketplace.core.data.local.dao.BuyerDao
import enp.oneroot.marketplace.core.data.local.mapper.toBuyer
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.domain.modal.Buyer
import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import enp.oneroot.marketplace.core.domain.util.map
import enp.oneroot.marketplace.core.presentation.utils.getCropName
import enp.oneroot.marketplace.home.data.remote.dto.BananaDto
import enp.oneroot.marketplace.home.data.remote.dto.DryCoconutDto
import enp.oneroot.marketplace.home.data.remote.dto.TenderCoconutDto
import enp.oneroot.marketplace.home.data.remote.dto.TurmericDto
import enp.oneroot.marketplace.home.data.remote.mapper.toBanana
import enp.oneroot.marketplace.home.data.remote.mapper.toDryCoconut
import enp.oneroot.marketplace.home.data.remote.mapper.toTenderCoconut
import enp.oneroot.marketplace.home.data.remote.mapper.toTurmeric
import enp.oneroot.marketplace.home.data.remote.networking.HomeDataSource
import enp.oneroot.marketplace.home.domain.HomeRepository
import enp.oneroot.marketplace.home.domain.modal.Crop
import enp.oneroot.marketplace.home.domain.modal.Turmeric
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class HomeRepositoryImpl(
	private val homeDataSource: HomeDataSource,
	private val buyerDao: BuyerDao,
	private val cropTypeManager: CropTypeManager,
//	private val pager: Pager<Int, CropEntity>
): HomeRepository {
	
	private val TAG = "HOME REPO"
	override suspend fun getCropList(
		page: Int,
		limit: Int
	): Result<List<Crop>, NetworkError> {
		val language = AppCompatDelegate.getApplicationLocales().toLanguageTags()
		val cropType = cropTypeManager.getCropType()
		val response = homeDataSource
			.getCropsList(
				crop = getCropName(cropType),
				page = page,
				limit = limit,
				language = language
			)
			.map{ response ->
				response.data.mapNotNull { cropDto ->
					when (cropDto) {
						is TenderCoconutDto -> cropDto.toTenderCoconut()
						is DryCoconutDto -> cropDto.toDryCoconut()
						is TurmericDto -> cropDto.toTurmeric()
						is BananaDto -> cropDto.toBanana()
						else -> null
					}
				}
			}
		
		Log.d(TAG, "getTenderCoconuts: $response")
		return response
	}
	
	override suspend fun getBuyerDetails(): Flow<Buyer> {
		return buyerDao.getBuyerDetails().map { it.toBuyer() }
	}
	
	override suspend fun getCropById(id: String): Result<Crop, NetworkError> {
		val language = AppCompatDelegate.getApplicationLocales().toLanguageTags()
		val cropType = cropTypeManager.getCropType()
		val response = homeDataSource
			.getCropById(
				crop = getCropName(cropType),
				id = id,
				language = language
			)
			.map { crop ->
				when (crop.data) {
					is TenderCoconutDto -> crop.data.toTenderCoconut()
					is DryCoconutDto -> crop.data.toDryCoconut()
					is TurmericDto -> crop.data.toTurmeric()
					is BananaDto -> crop.data.toBanana()
				}
			}
		
		Log.d(TAG, "getTenderCoconuts: $response")
		return response
	}
}