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

private val  cropTypeMap = mapOf(
	CropTypes.TENDER_COCONUT to mapOf(
		"en" to "Tender Coconut",
		"kn" to "ಕೋಮಲ ತೆಂಗಿನಕಾಯಿ",
		"hi" to "नारियल पानी",
		"ta" to "மென்மையான தேங்காய்"
	),
	CropTypes.DRY_COCONUT to mapOf(
		"en" to "Dry Coconut",
		"kn" to "ಒಣ ತೆಂಗಿನಕಾಯಿ",
		"hi" to "सूखा नारियल",
		"ta" to "உலர்ந்த தேங்காய்"
	),
	CropTypes.TURMERIC to mapOf(
		"en" to "Turmeric",
		"kn" to "ಅರಿಶಿನ",
		"hi" to "हल्दी",
		"ta" to "மஞ்சள்"
	),
	CropTypes.BANANA to mapOf(
		"en" to "Banana",
		"kn" to "ಮಾಡಿ",
		"hi" to "केला",
		"ta" to "செய்"
	)
)

fun getCropType(cropName: String): CropTypes{
	return when(cropName.uppercase()){
		"TENDER COCONUT" -> CropTypes.TENDER_COCONUT
		"DRY COCONUT" -> CropTypes.DRY_COCONUT
		"TURMERIC" -> CropTypes.TURMERIC
		"BANANA" -> CropTypes.BANANA
		else -> CropTypes.TENDER_COCONUT
	}
}

fun getCropType(cropName: String, language: String): CropTypes? {
	return cropTypeMap.entries.firstOrNull { (_, names) ->
		names[language]?.equals(cropName, ignoreCase = true) == true
	}?.key
}

fun getCropName(cropType: CropTypes): String{
	return when(cropType){
		CropTypes.TENDER_COCONUT -> "Tender Coconut"
		CropTypes.DRY_COCONUT -> "Dry Coconut"
		CropTypes.TURMERIC -> "Turmeric"
		CropTypes.BANANA -> "Banana"
	}
}

fun getCropName(cropType: CropTypes, language: String): String {
	return cropTypeMap[cropType]?.get(language)!!
}

fun getEnglishCropName(cropName: String, language: String): String? {
	return cropTypeMap.entries.firstOrNull { (_, names) ->
		names[language]?.equals(cropName, ignoreCase = true) == true
	}?.value?.get("en")
}