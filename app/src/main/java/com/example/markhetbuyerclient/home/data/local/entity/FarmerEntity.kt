package com.example.markhetbuyerclient.home.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "farmer")
data class FarmerEntity(
	@PrimaryKey val farmerId: String,
	val cropNames: String? = null,
	val dailyPrice: Double? = null,
	val deviceId: String? = null,
	val farmerDistrict: String? = null,
	val fcmToken: String? = null,
	val identity: String? = null,
	val farmerIsVerified: Boolean? = null,
	val language: String? = null,
	val mobileNumber: String? = null,
	val name: String? = null,
	val pincode: String? = null,
	val farmerTaluk: String? = null,
	val farmerVillage: String? = null
)
