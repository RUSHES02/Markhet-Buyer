package com.example.markhetbuyerclient.home.data.local.dao

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.example.markhetbuyerclient.home.data.local.entity.TenderCoconutEntity

@Dao
interface TenderCoconutDao {
	@Upsert
	suspend fun upsertAll(tenderCoconuts: List<TenderCoconutEntity>)
	
	@Query("SELECT * FROM tenderCoconut")
	fun pagingSource(): PagingSource<Int, TenderCoconutEntity>
	
	@Query("DELETE FROM tenderCoconut")
	suspend fun clearAll()
}