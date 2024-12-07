package com.example.markhetbuyerclient.core.data.local.mapper

import com.example.markhetbuyerclient.core.domain.modal.Buyer
import com.example.markhetbuyerclient.core.data.local.entity.BuyerEntity

fun Buyer.toBuyerEntity(): BuyerEntity{
	return BuyerEntity(
		id = id!!,
		crops = crops!!,
		district = district!!,
		isVerified = isVerified!!,
		language = language!!,
		mobileNumber = mobileNumber!!,
		name = name!!,
		pincode = pincode!!,
		taluk = taluk!!,
		village = village!!
	)
}

fun BuyerEntity.toBuyer(): Buyer{
	return Buyer(
		id = id,
		crops = crops,
		district = district,
		isVerified = isVerified,
		language = language,
		mobileNumber = mobileNumber,
		name = name,
		pincode = pincode,
		taluk = taluk,
		village = village
	)
}