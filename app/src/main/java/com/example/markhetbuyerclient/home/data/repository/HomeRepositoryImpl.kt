package com.example.markhetbuyerclient.home.data.repository

import android.util.Log
import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.PagingSource
import androidx.paging.map
import com.example.markhetbuyerclient.core.data.local.CropTypeManager
import com.example.markhetbuyerclient.core.data.local.dao.BuyerDao
import com.example.markhetbuyerclient.core.data.local.mapper.toBuyer
import com.example.markhetbuyerclient.core.domain.CropTypes
import com.example.markhetbuyerclient.core.domain.modal.Buyer
import com.example.markhetbuyerclient.core.domain.util.NetworkError
import com.example.markhetbuyerclient.core.domain.util.Result
import com.example.markhetbuyerclient.home.data.local.database.CropDatabase
import com.example.markhetbuyerclient.home.data.local.entity.CropEntity
import com.example.markhetbuyerclient.home.data.local.entity.TenderCoconutEntity
import com.example.markhetbuyerclient.home.data.local.mapper.toTenderCoconut
import com.example.markhetbuyerclient.home.data.remote.networking.HomeDataSource
import com.example.markhetbuyerclient.home.domain.HomeRepository
import com.example.markhetbuyerclient.home.domain.modal.Crop
import com.example.markhetbuyerclient.home.domain.modal.TenderCoconut
import com.example.markhetbuyerclient.home.presentation.state.FiltersState
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map

class HomeRepositoryImpl(
	private val buyerDao: BuyerDao,
	private val cropDatabase: CropDatabase,
	private val homeDataSource: HomeDataSource,
//	private val pager: Pager<Int, CropEntity>
	private val cropTypeManager: CropTypeManager
): HomeRepository {
	
	private val TAG = "HOME REPO"
	private val filtersFlow = MutableStateFlow(FiltersState())
	
	@OptIn(ExperimentalPagingApi::class, ExperimentalCoroutinesApi::class, FlowPreview::class)
	override suspend fun getTenderCoconuts(): Flow<PagingData<Crop>> {
		return filtersFlow
//			.debounce(300) // Prevent rapid state emissions
//			.distinctUntilChanged() // Avoid duplicate emissions
			.flatMapLatest { filterParams ->
				Log.d(TAG, "Fetching tender coconuts with filters: $filterParams")
				Pager(
					config = PagingConfig(pageSize = 10),
					remoteMediator = CropsRemoteMediator(
						cropsDatabase = cropDatabase,
						homeDataSource = homeDataSource
					),
					pagingSourceFactory = {
						val cropType = cropTypeManager.getCropType()
						when (cropType){
							CropTypes.TENDER_COCONUT -> {
								cropDatabase.tenderCoconutDao.getFilteredTenderCoconuts(
									districts = filterParams.districts.map { it.name },
									taluks = filterParams.taluks.map { it.name },
									verified = filterParams.verified.isSelected,
									harvested = filterParams.harvested.isSelected,
									varieties = filterParams.varieties.map { it.name }
								)
							}
							
							CropTypes.DRY_COCONUT -> TODO()
							CropTypes.TURMERIC -> TODO()
							CropTypes.BANANA -> TODO()
						} as PagingSource<Int, CropEntity>
						
					}
				).flow.map { pagingData ->
					pagingData.map { cropEntity ->
						when (cropEntity) {
							is TenderCoconutEntity -> cropEntity.toTenderCoconut() as Crop
							else -> throw IllegalArgumentException("Unsupported crop entity type")
						}
					}
				}
			}.catch { e ->
				Log.e(TAG, "Error fetching crops: ${e.message}", e)
				emit(PagingData.empty())
			}
	}
	
	override suspend fun getDryCoconuts(
		page: Int,
		limit: Int
	): Result<TenderCoconut, NetworkError> {
		TODO("Not yet implemented")
	}
	
	override suspend fun getBanana(
		page: Int,
		limit: Int
	): Result<TenderCoconut, NetworkError> {
		TODO("Not yet implemented")
	}
	
	override suspend fun getTurmeric(
		page: Int,
		limit: Int
	): Result<TenderCoconut, NetworkError> {
		TODO("Not yet implemented")
	}
	
	override suspend fun getBuyerDetails(): Flow<Buyer> {
		return buyerDao.getBuyerDetails().map { it.toBuyer() }
	}
	
	override fun setFilterState(filters: MutableStateFlow<FiltersState>) {
		if (filtersFlow.value != filters.value) {
			filtersFlow.value = filters.value
		}
	}
}