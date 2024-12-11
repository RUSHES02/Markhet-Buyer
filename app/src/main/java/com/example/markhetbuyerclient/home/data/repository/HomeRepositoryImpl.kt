package com.example.markhetbuyerclient.home.data.repository

import com.example.markhetbuyerclient.core.data.local.dao.BuyerDao
import com.example.markhetbuyerclient.core.data.local.mapper.toBuyer
import com.example.markhetbuyerclient.core.domain.modal.Buyer
import com.example.markhetbuyerclient.core.domain.util.NetworkError
import com.example.markhetbuyerclient.core.domain.util.Result
import com.example.markhetbuyerclient.home.data.remote.networking.HomeDataSource
import com.example.markhetbuyerclient.home.domain.HomeRepository
import com.example.markhetbuyerclient.home.domain.modal.TenderCoconut
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class HomeRepositoryImpl(
	private val homeDataSource: HomeDataSource,
	private val buyerDao: BuyerDao
): HomeRepository {
	override suspend fun getTenderCoconuts(
		page: Int,
		limit: Int
	): Result<List<TenderCoconut>, NetworkError> {
		val response = homeDataSource.getTenderCoconut(
			page = page,
			limit = limit
		)
		
		return response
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
}