package com.example.markhetbuyerclient.home.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.markhetbuyerclient.home.data.local.dao.TenderCoconutDao
import com.example.markhetbuyerclient.home.data.local.entity.CoordinatesEntity
import com.example.markhetbuyerclient.home.data.local.entity.FarmEntity
import com.example.markhetbuyerclient.home.data.local.entity.FarmerEntity
import com.example.markhetbuyerclient.home.data.local.entity.TenderCoconutEntity
import com.example.markhetbuyerclient.home.data.local.mapper.StringListConverter

@Database(
	entities = [TenderCoconutEntity::class, FarmEntity::class, FarmerEntity::class, CoordinatesEntity:: class],
	version = 1
)
@TypeConverters(StringListConverter::class)
abstract class CropDatabase: RoomDatabase() {
	abstract val tenderCoconutDao: TenderCoconutDao
}