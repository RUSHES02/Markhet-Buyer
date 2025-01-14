package com.example.markhetbuyerclient.home.domain

class DryCoconutFilters {
	companion object{
		val districtMap = mapOf(
			"en" to listOf("Chamarajanagar", "Mandya", "Hassan", "Tumkur", "Ramnagar"),
			"hi" to listOf("समराजनगर", "मंडिया", "हासन", "तुमकुर", "रामनगर"),
			"kn" to listOf("ಚಾಮರಾಜನಗರ", "ಮಂಡ್ಯ", "ಹಾಸನ", "ತುಮಕೂರು", "ರಾಮನಗರ"),
			"ta" to listOf("சாமராஜநகர்", "மாண்டியா", "ஹாசன்", "தும்கூர்", "ராம்நகர்")
		)
		
		val talukMap = mapOf(
			"en" to listOf("Talvandi"),
			"hi" to listOf("तलवंडी"),
			"kn" to listOf("ತಲವಾಂಡಿ"),
			"ta" to listOf("தல்வாண்டி")
		)
		
		val varietyMap = mapOf(
			"en" to listOf("Naati"),
			"hi" to listOf("नाटी"),
			"kn" to listOf("ನಾಟಿ"),
			"ta" to listOf("நாட்டி")
		)
		
	}
}