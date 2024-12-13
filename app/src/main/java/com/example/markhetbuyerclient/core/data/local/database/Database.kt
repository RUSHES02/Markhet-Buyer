package com.example.markhetbuyerclient.core.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.markhetbuyerclient.core.data.local.dao.BuyerDao
import com.example.markhetbuyerclient.core.data.local.entity.BuyerEntity
import com.example.markhetbuyerclient.priceControl.data.local.dao.PriceDao
import com.example.markhetbuyerclient.priceControl.data.local.entity.PriceEntity

@Database(
	entities = [BuyerEntity::class, PriceEntity:: class],
	version = 1
)
abstract class AppDatabase: RoomDatabase() {
	
	abstract val buyerDao: BuyerDao
	
	abstract val priceDao: PriceDao
}