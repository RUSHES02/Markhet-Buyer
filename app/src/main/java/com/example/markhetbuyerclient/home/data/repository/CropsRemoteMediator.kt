package com.example.markhetbuyerclient.home.data.repository

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresExtension
import androidx.paging.ExperimentalPagingApi
import androidx.paging.LoadType
import androidx.paging.PagingState
import androidx.paging.RemoteMediator
import androidx.room.withTransaction
import com.example.markhetbuyerclient.core.domain.util.NetworkError
import com.example.markhetbuyerclient.core.domain.util.Result
import com.example.markhetbuyerclient.core.domain.util.onError
import com.example.markhetbuyerclient.core.domain.util.onSuccess
import com.example.markhetbuyerclient.home.data.local.database.CropDatabase
import com.example.markhetbuyerclient.home.data.local.entity.CropEntity
import com.example.markhetbuyerclient.home.data.remote.networking.HomeDataSource
import java.io.IOException

@OptIn(ExperimentalPagingApi::class)
class CropsRemoteMediator(
	private val cropsDatabase: CropDatabase,
	private val homeDataSource: HomeDataSource
): RemoteMediator<Int, CropEntity>() {
	private val TAG = "CROP REMOTE MEDIATOR"
	@RequiresExtension(extension = Build.VERSION_CODES.S, version = 7)
	override suspend fun load(
		loadType: LoadType,
		state: PagingState<Int, CropEntity>
	): MediatorResult {
		return try {
			val loadKey = when(loadType) {
				LoadType.REFRESH -> 1
				LoadType.PREPEND -> return MediatorResult.Success(
					endOfPaginationReached = true
				)
				LoadType.APPEND -> {
					val lastItem = state.lastItemOrNull()
					if(lastItem == null) {
						1
					} else {
						(lastItem.serial / state.config.pageSize) + 1
					}
				}
			}
			
			val cropsResponse = homeDataSource.getTenderCoconut(
				page = loadKey,
				limit = state.config.pageSize
			)
			
			cropsResponse
				.onSuccess { crops ->
					cropsDatabase.withTransaction {
						if (loadType == LoadType.REFRESH) {
							cropsDatabase.tenderCoconutDao.clearAll()
						}
						Log.d(TAG, "load: $crops")
//						cropsDatabase.tenderCoconutDao.upsertAll(crops)
						
					}
				}
				.onError { error ->
					return when (error) {
						is NetworkError.NoInternet -> MediatorResult.Error(IOException("No internet connection"))
						is NetworkError.Serialization -> MediatorResult.Error(IOException("Serialization error"))
						is NetworkError.UnknownError -> MediatorResult.Error(IOException("Unknown error occurred"))
						else -> MediatorResult.Error(IOException(error.message))
					}
				}
			
			MediatorResult.Success(
				endOfPaginationReached = cropsResponse is Result.Success && cropsResponse.data.data.isEmpty()
			)
		} catch (e: Exception) {
			MediatorResult.Error(e)
		}
	}
}