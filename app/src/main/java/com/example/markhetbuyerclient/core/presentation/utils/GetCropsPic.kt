package com.example.markhetbuyerclient.core.presentation.utils

import android.util.Log
import com.example.markhetbuyerclient.R
import com.example.markhetbuyerclient.core.domain.CropTypes

fun getCropsPic(cropType: CropTypes): Int {
	Log.d("TAG", "getCropType: $cropType")
	return when(cropType){
		CropTypes.TENDER_COCONUT -> R.drawable.ic_ten_coconut
		CropTypes.DRY_COCONUT -> R.drawable.ic_dry_coconut
		CropTypes.TURMERIC -> R.drawable.ic_turmeric
		CropTypes.BANANA -> R.drawable.ic_banana
	}
}


fun getCropType(cropName: String): CropTypes{
	return when(cropName.uppercase()){
		"TENDER COCONUT" -> CropTypes.TENDER_COCONUT
		"DRY COCONUT" -> CropTypes.DRY_COCONUT
		"TURMERIC" -> CropTypes.TURMERIC
		"BANANA" -> CropTypes.BANANA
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