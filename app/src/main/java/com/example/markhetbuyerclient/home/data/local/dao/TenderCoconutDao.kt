package com.example.markhetbuyerclient.home.data.local.dao

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.example.markhetbuyerclient.home.data.local.entity.CropEntity
import com.example.markhetbuyerclient.home.data.local.entity.TenderCoconutEntity

@Dao
interface TenderCoconutDao {
	@Upsert
	suspend fun upsertAll(tenderCoconuts: List<TenderCoconutEntity>)
	
	@Query("SELECT * FROM tenderCoconut")
	fun pagingSource(): PagingSource<Int, TenderCoconutEntity>
	
	@Query("DELETE FROM tenderCoconut")
	suspend fun clearAll()
	
	@Query("""
        SELECT * FROM tenderCoconut
        WHERE (:districts IS NULL OR district IN (:districts))
        AND (:taluks IS NULL OR taluk IN (:taluks))
        AND (:verified IS NULL OR farmIsVerified = :verified)
        AND (:harvested IS NULL OR isReadyToHarvest = :harvested)
        AND (:varieties IS NULL OR tenderCoconutVariety IN (:varieties))
    """)
	fun getFilteredTenderCoconuts(
		districts: List<String>?,
		taluks: List<String>?,
		verified: Boolean?,
		harvested: Boolean?,
		varieties: List<String>?
	): PagingSource<Int, TenderCoconutEntity>
}