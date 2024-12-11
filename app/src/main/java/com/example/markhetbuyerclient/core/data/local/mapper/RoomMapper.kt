package com.example.markhetbuyerclient.core.data.local.mapper

import com.example.markhetbuyerclient.core.domain.modal.Buyer
import com.example.markhetbuyerclient.core.data.local.entity.BuyerEntity
import com.example.markhetbuyerclient.core.domain.CropTypes

fun Buyer.toBuyerEntity(): BuyerEntity{
	return BuyerEntity(
		id = id!!,
		crops = getCropName(crops),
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
		crops = getCropType(crops),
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

fun getCropType(cropName: String): CropTypes{
	return when(cropName){
		"Tender Coconut" -> CropTypes.TENDER_COCONUT
		"Dry Coconut" -> CropTypes.DRY_COCONUT
		"Turmeric" -> CropTypes.TURMERIC
		"Banana" -> CropTypes.BANANA
		else -> CropTypes.TENDER_COCONUT
	}
}

fun getCropName(cropType: CropTypes): String{
	return when(cropType){
		CropTypes.TENDER_COCONUT -> "Tender Coconut"
		CropTypes.DRY_COCONUT -> "Dry Coconut"
		CropTypes.TURMERIC -> "Turmeric"
		CropTypes.BANANA -> "Banana"
	}
}