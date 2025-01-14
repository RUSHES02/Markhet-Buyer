package com.example.markhetbuyerclient.home.domain

class TenderCocFilters {
	companion object{
		val districtMap = mapOf(
			"en" to listOf("Chamarajanagar", "Mandya"),
			"hi" to listOf("चामराजनगर", "मांड्या"),
			"kn" to listOf("ಸಮರಾಜನಗರ", "ಮಂಡಿಯಾ"),
			"ta" to listOf("சாமராஜநகர்", "மாண்டியா")
		)
		
		val talukMap = mapOf(
			"en" to listOf("Nanjangud", "Talvandi", "Holenarsipur", "Channarayapatna", "Channapatna"),
			"hi" to listOf("नंजनगुड", "तलवंडी", "होलेनारासिपुर", "चन्नारायपटना", "चन्नापटना"),
			"kn" to listOf("ನಂಜನಗುಡಿ", "ತಳ್ವಂಡಿ", "ಹೊಳೆನರಸೀಪುರ", "ಸಣ್ಣನಾರಾಯಣ", "ಸಣ್ಣನಾರಾಯಣ"),
			"ta" to listOf("நஞ்சன்கூடு", "தாளவண்டி", "ஹோலனர்சீப்பூர்", "சன்னராயப்பட்டணா", "சன்னப்பட்டணா")
		)
		
		val varietyMap = mapOf(
			"en" to listOf("Naati"),
			"hi" to listOf("नाटी"),
			"kn" to listOf("ನಾಟಿ"),
			"ta" to listOf("நாட்டி")
		)
		
	}
}