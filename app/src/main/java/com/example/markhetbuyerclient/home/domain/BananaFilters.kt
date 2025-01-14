package com.example.markhetbuyerclient.home.domain

class BananaFilters {
	companion object{
		val districtMap = mapOf(
			"en" to listOf("Chamarajanagar", "Mandya"),
			"hi" to listOf("चामराजनगर", "मांड्या"),
			"kn" to listOf("ಸಮರಾಜನಗರ", "ಮಂಡಿಯಾ"),
			"ta" to listOf("சாமராஜநகர்", "மாண்டியா")
		)
		
		val talukMap = mapOf(
			"en" to listOf("Nanjangud", "Talvandi", "Bannur", "Channapatna"),
			"hi" to listOf("नंजनगुडी", "धालवंडी", "पन्नुरा", "चन्नपट्टी"),
			"kn" to listOf("ನಂಜನಗೂಡು", "ತಳವಂಡಿ", "ಬನ್ನೂರು", "ಚನ್ನಪಟ್ಟಣ"),
			"ta" to listOf("நஞ்சன்கூடு", "தலவண்டி", "பன்னூர்", "சன்னபட்னா")
		)
		
		val varietyMap = mapOf(
			"en" to listOf("G9", "Yelakki", "Nendra", "Red"),
			"hi" to listOf("जी9", "एळक्की", "नेन्द्र", "लाल"),
			"kn" to listOf("ಜಿ9", "ಎಳಕ್ಕಿ", "ನೆಂದ್ರ", "ಕೆಂಪು"),
			"ta" to listOf("ஜி9", "யேலக்கி", "நென்றா", "சிவப்பு")
		)
		
	}
}