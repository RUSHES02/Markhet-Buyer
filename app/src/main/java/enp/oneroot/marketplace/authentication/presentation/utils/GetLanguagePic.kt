package enp.oneroot.marketplace.authentication.presentation.utils

import enp.oneroot.marketplace.R

fun getLanguagePic(language: String): Int  {
	return when(language){
		"en" -> R.drawable.img_eng
		"hi" -> R.drawable.img_hindi
		"ta" -> R.drawable.img_tamil
		"ka" -> R.drawable.img_kanada
		else -> R.drawable.img_eng
	}
}