package com.example.markhetbuyerclient.home.data.repository

import android.util.Log
import androidx.paging.Pager
import androidx.paging.PagingData
import androidx.paging.map
import com.example.markhetbuyerclient.core.data.local.dao.BuyerDao
import com.example.markhetbuyerclient.core.data.local.mapper.toBuyer
import com.example.markhetbuyerclient.core.domain.modal.Buyer
import com.example.markhetbuyerclient.core.domain.util.NetworkError
import com.example.markhetbuyerclient.core.domain.util.Result
import com.example.markhetbuyerclient.home.data.local.entity.CropEntity
import com.example.markhetbuyerclient.home.data.local.entity.TenderCoconutEntity
import com.example.markhetbuyerclient.home.data.local.mapper.toTenderCoconut
import com.example.markhetbuyerclient.home.domain.HomeRepository
import com.example.markhetbuyerclient.home.domain.modal.Crop
import com.example.markhetbuyerclient.home.domain.modal.TenderCoconut
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class HomeRepositoryImpl(
	private val buyerDao: BuyerDao,
	private val pager: Pager<Int, CropEntity>
): HomeRepository {
	
	private val TAG = "HOME REPO"
	
	override suspend fun getTenderCoconuts(): Flow<PagingData<Crop>> {
		val response = pager
			.flow
			.map { pagingData ->
				pagingData.map { cropEntity ->
					when (cropEntity) {
						is TenderCoconutEntity -> cropEntity.toTenderCoconut() as Crop
						else -> throw IllegalArgumentException("Unsupported crop entity type: ${cropEntity::class.simpleName}")
					}
				}
			}
		
		Log.d(TAG, "getTenderCoconuts: $response")
		return response
	}
	
	//	override suspend fun getTenderCoconuts(
//		page: Int,
//		limit: Int
//	): Result<List<TenderCoconut>, NetworkError> {
//		val response = homeDataSource.getTenderCoconut(
//			page = page,
//			limit = limit
//		)
//
//		return response
//	}
//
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
}