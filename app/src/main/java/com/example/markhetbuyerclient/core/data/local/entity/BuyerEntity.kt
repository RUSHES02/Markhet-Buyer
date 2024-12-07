package com.example.markhetbuyerclient.core.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class BuyerEntity (
	@PrimaryKey
	val id: String,
	val crops: String,
	val district: String,
	val isVerified: Boolean,
	val language: String,
	val mobileNumber: String,
	val name: String,
	val pincode: String,
	val taluk: String,
	val village: String
)