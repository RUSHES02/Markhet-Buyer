package com.example.markhetbuyerclient.authentication.presentation.utils

import com.example.markhetbuyerclient.R

fun getLanguagePic(language: String): Int  {
	return when(language){
		"en" -> R.drawable.img_eng
		"hi" -> R.drawable.img_hindi
		"ta" -> R.drawable.img_tamil
		"ka" -> R.drawable.img_kanada
		else -> R.drawable.img_eng
	}
}