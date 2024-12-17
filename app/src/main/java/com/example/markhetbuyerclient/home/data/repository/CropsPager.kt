package com.example.markhetbuyerclient.home.data.repository

import android.util.Log
import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingSource
import com.example.markhetbuyerclient.core.data.local.CropTypeManager
import com.example.markhetbuyerclient.core.domain.CropTypes
import com.example.markhetbuyerclient.home.data.local.database.CropDatabase
import com.example.markhetbuyerclient.home.data.local.entity.CropEntity
import com.example.markhetbuyerclient.home.data.remote.networking.HomeDataSource

@OptIn(ExperimentalPagingApi::class)
fun cropsPager(
	cropDatabase: CropDatabase,
	homeDataSource: HomeDataSource,
	cropTypeManager: CropTypeManager
): Pager<Int, CropEntity> {
	return Pager(
		config = PagingConfig(pageSize = 10),
		remoteMediator = CropsRemoteMediator(
			cropsDatabase = cropDatabase,
			homeDataSource = homeDataSource
		),
		pagingSourceFactory = {
			val cropType = cropTypeManager.getCropType()
			when (cropType){
				CropTypes.TENDER_COCONUT -> {
					Log.d("CROP PAGER", "cropsPager: tender coconut")
					cropDatabase.tenderCoconutDao.pagingSource()
				}
				
				CropTypes.DRY_COCONUT -> TODO()
				CropTypes.TURMERIC -> TODO()
				CropTypes.BANANA -> TODO()
			} as PagingSource<Int, CropEntity>
		}
	)
}