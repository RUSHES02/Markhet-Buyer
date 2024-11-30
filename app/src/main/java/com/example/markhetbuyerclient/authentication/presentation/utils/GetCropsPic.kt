package com.example.markhetbuyerclient.authentication.presentation.utils

import com.example.markhetbuyerclient.R

fun getCropsPic(crop: String): Int  {
	return when(crop.uppercase()){
		"TENDER COCONUT" -> R.drawable.img_tender_coconut
		"DRY COCONUT" -> R.drawable.img_dry_coconut
		"BANANA" -> R.drawable.img_banana
		"TURMERIC" -> R.drawable.img_turmeric
		else -> R.drawable.img_tender_coconut
	}
}