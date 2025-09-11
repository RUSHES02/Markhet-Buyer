package enp.oneroot.marketplace.core.presentation.utils

import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.core.domain.CropTypes

/**
 * Retrieves the drawable resource ID for a given crop type.
 *
 * This function maps a [CropTypes] enum value to its corresponding drawable resource ID.
 * It's used to fetch the appropriate image for each type of crop.
 *
 * @param cropType The type of crop for which to retrieve the image.
 * @return The drawable resource ID associated with the given crop type.
 */
fun getCropsPic(cropType: CropTypes): Int {
	return when(cropType){
		CropTypes.TENDER_COCONUT -> R.drawable.ic_ten_coconut
		CropTypes.DRY_COCONUT -> R.drawable.ic_dry_coconut
		CropTypes.TURMERIC -> R.drawable.ic_turmeric
		CropTypes.BANANA -> R.drawable.ic_banana
		CropTypes.SUNFLOWER -> R.drawable.ic_sunflower
		CropTypes.MAIZE -> R.drawable.ic_corn
//		CropTypes.SWEET_LIME -> R.drawable.ic_sweetlime
//		CropTypes.LIME -> R.drawable.ic_lime
//		CropTypes.RICE -> R.drawable.ic_rice
//		CropTypes.CHILLI -> R.drawable.ic_chilli
//		CropTypes.GINGER -> R.drawable.ic_ginger
//		CropTypes.DRY_GINGER -> R.drawable.ic_dry_ginger
//		CropTypes.ARECANUT -> R.drawable.ic_arecanut
//		CropTypes.RAGI -> R.drawable.ic_ragi
//		CropTypes.SOYA -> R.drawable.ic_soya
//		CropTypes.TOMATO -> R.drawable.ic_tomato
//		CropTypes.PAPAYA -> R.drawable.ic_papaya
		CropTypes.OTHER -> R.drawable.ic_no_crop
	}
}

private val  cropTypeMap = mapOf(
	CropTypes.TENDER_COCONUT to mapOf(
		"en" to "Tender Coconut",
		"kn" to "ಎಳನೀರು",
		"hi" to "नारियल पानी",
		"ta" to "இளநீர்",
		"te" to "కొబ్బరి బోండాం"
	),
	CropTypes.DRY_COCONUT to mapOf(
		"en" to "Dry Coconut",
		"kn" to "ಒಣ ತೆಂಗಿನಕಾಯಿ",
		"hi" to "सूखा नारियल",
		"ta" to "உலர் தேங்காய்",
		"te" to "టెంకాయ"
	),
	CropTypes.TURMERIC to mapOf(
		"en" to "Turmeric",
		"kn" to "ಅರಿಶಿಣ",
		"hi" to "हल्दी",
		"ta" to "மஞ்சள்",
		"te" to "పసుపు"
	),
	CropTypes.BANANA to mapOf(
		"en" to "Banana",
		"kn" to "ಬಾಳೆಹಣ್ಣು",
		"hi" to "केला",
		"ta" to "வாழைப்பழம்",
		"te" to "అరటి"
	),
	CropTypes.SUNFLOWER to mapOf(
		"en" to "Sunflower",
		"kn" to "ಸೂರ್ಯಕಾಂತಿ",
		"hi" to "सूरजमुखी",
		"ta" to "சூரியகாந்தி",
		"te" to "పొద్దుతిరుగుడు"
	),
	CropTypes.MAIZE to mapOf(
		"en" to "Maize",
		"kn" to "ಜೋಳ",
		"hi" to "मक्का",
		"ta" to "சோளம்",
		"te" to "మొక్కజొన్న"
	),
//	CropTypes.SWEET_LIME to mapOf(
//		"en" to "Sweet Lime",
//		"kn" to "ಮೋಸಂಬಿ",
//		"hi" to "मौसंबी",
//		"ta" to "சாத்துக்குடி",
//		"te" to "బత్తాయి"
//	),
//	CropTypes.LIME to mapOf(
//		"en" to "Lime",
//		"kn" to "ಲಿಂಬೆಹಣ್ಣು",
//		"hi" to "नींबू",
//		"ta" to "எலுமிச்சை",
//		"te" to "నిమ్మకాయ"
//	),
//	CropTypes.RICE to mapOf(
//		"en" to "Rice",
//		"kn" to "ಅಕ್ಕಿ",
//		"hi" to "चावल",
//		"ta" to "அரிசி",
//		"te" to "బియ్యం"
//	),
//	CropTypes.CHILLI to mapOf(
//		"en" to "Chilli",
//		"kn" to "ಮೆಣಸಿನಕಾಯಿ",
//		"hi" to "मिर्च",
//		"ta" to "மிளகாய்",
//		"te" to "మిర్చి"
//	),
//	CropTypes.GINGER to mapOf(
//		"en" to "Ginger",
//		"kn" to "ಶುಂಠಿ",
//		"hi" to "अदरक",
//		"ta" to "இஞ்சி",
//		"te" to "అల్లం"
//	),
//	CropTypes.DRY_GINGER to mapOf(
//		"en" to "Dry Ginger",
//		"kn" to "ಒಣ ಶುಂಠಿ",
//		"hi" to "सौंठ",
//		"ta" to "உலர் இஞ்சி",
//		"te" to "వేడిన అల్లం"
//	),
//	CropTypes.ARECANUT to mapOf(
//		"en" to "Arecanut",
//		"kn" to "ಅಡಿಕೆ",
//		"hi" to "सुपारी",
//		"ta" to "பாக்கு",
//		"te" to "పాక"
//	),
//	CropTypes.RAGI to mapOf(
//		"en" to "Ragi",
//		"kn" to "ರಾಗಿ",
//		"hi" to "रागी",
//		"ta" to "கேழ்வரகு",
//		"te" to "రాగి"
//	),
//	CropTypes.SOYA to mapOf(
//		"en" to "Soybean",
//		"kn" to "ಸೋಯಾಬೀನ್",
//		"hi" to "सोयाबीन",
//		"ta" to "சோயா",
//		"te" to "సోయాబీన్"
//	),
//	CropTypes.TOMATO to mapOf(
//		"en" to "Tomato",
//		"kn" to "ಟೊಮೇಟೊ",
//		"hi" to "टमाटर",
//		"ta" to "தக்காளி",
//		"te" to "టమాట"
//	),
//	CropTypes.PAPAYA to mapOf(
//		"en" to "Papaya",
//		"kn" to "ಪಪ್ಪಾಯಿ",
//		"hi" to "पपीता",
//		"ta" to "பப்பாளி",
//		"te" to "బొప్పాయి"
//	)
)

fun getCropType(cropName: String): CropTypes {
	return when (cropName.uppercase()) {
		"TENDER_COCONUT" -> CropTypes.TENDER_COCONUT
		"TENDER COCONUT" -> CropTypes.TENDER_COCONUT
		"DRY_COCONUT" -> CropTypes.DRY_COCONUT
		"DRY COCONUT" -> CropTypes.DRY_COCONUT
		"TURMERIC" -> CropTypes.TURMERIC
		"BANANA" -> CropTypes.BANANA
		"SUNFLOWER" -> CropTypes.SUNFLOWER
		"MAIZE" -> CropTypes.MAIZE
//		"SWEET LIME" -> CropTypes.SWEET_LIME
//		"LIME" -> CropTypes.LIME
//		"RICE" -> CropTypes.RICE
//		"CHILLI" -> CropTypes.CHILLI
//		"GINGER" -> CropTypes.GINGER
//		"DRY GINGER" -> CropTypes.DRY_GINGER
//		"ARECANUT" -> CropTypes.ARECANUT
//		"RAGI" -> CropTypes.RAGI
//		"SOYA" -> CropTypes.SOYA
//		"TOMATO" -> CropTypes.TOMATO
//		"PAPAYA" -> CropTypes.PAPAYA
		else -> CropTypes.OTHER // fallback
	}
}

fun getCropType(cropName: String, language: String): CropTypes? {
	return cropTypeMap.entries.firstOrNull { (_, names) ->
		names[language]?.equals(cropName, ignoreCase = true) == true
	}?.key
}

fun getCropName(cropType: CropTypes): String {
	return when (cropType) {
		CropTypes.TENDER_COCONUT -> "Tender Coconut"
		CropTypes.DRY_COCONUT -> "Dry Coconut"
		CropTypes.TURMERIC -> "Turmeric"
		CropTypes.BANANA -> "Banana"
		CropTypes.SUNFLOWER -> "Sunflower"
		CropTypes.MAIZE -> "Maize"
//		CropTypes.SWEET_LIME -> "Sweet Lime"
//		CropTypes.LIME -> "Lime"
//		CropTypes.RICE -> "Rice"
//		CropTypes.CHILLI -> "Chilli"
//		CropTypes.GINGER -> "Ginger"
//		CropTypes.DRY_GINGER -> "Dry Ginger"
//		CropTypes.ARECANUT -> "Arecanut"
//		CropTypes.RAGI -> "Ragi"
//		CropTypes.SOYA -> "Soybean"
//		CropTypes.TOMATO -> "Tomato"
//		CropTypes.PAPAYA -> "Papaya"
		CropTypes.OTHER -> "Other"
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

fun getPriceUnit(cropType: CropTypes): String {
	val unitMap = mapOf(
		CropTypes.TENDER_COCONUT to "nut",
		CropTypes.DRY_COCONUT to "kg",
		CropTypes.TURMERIC to "kg",
		CropTypes.BANANA to "kg",
		CropTypes.MAIZE to "quintal",
		CropTypes.SUNFLOWER to "quintal",
		CropTypes.OTHER to "kg",
	)

	return unitMap[cropType]!!
}
