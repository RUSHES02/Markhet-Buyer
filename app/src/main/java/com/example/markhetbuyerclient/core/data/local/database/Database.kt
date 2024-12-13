package com.example.markhetbuyerclient.core.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.markhetbuyerclient.core.data.local.dao.BuyerDao
import com.example.markhetbuyerclient.core.data.local.entity.BuyerEntity

@Database(
	entities = [BuyerEntity::class],
	version = 1
)
abstract class AppDatabase: RoomDatabase() {
	
	abstract val buyerDao: BuyerDao
	
}