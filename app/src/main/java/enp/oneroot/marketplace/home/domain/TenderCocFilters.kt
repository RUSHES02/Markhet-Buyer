package enp.oneroot.marketplace.home.domain

/**
 * The `TenderCocFilters` class provides static maps for filtering dry coconut data based on different criteria
 * such as district, taluk, and variety, supporting multiple languages.
 *
 * It acts as a central repository for language-specific filter options, making it easy to access and use
 * these values across different parts of the application.
 *
 * Usage:
 * ```
 *  val englishDistricts = TenderCocFilters.districtMap["en"]
 *  val kannadaTaluks = TenderCocFilters.talukMap["kn"]
 *  val hindiVarieties = TenderCocFilters.varietyMap["hi"]
 * ```
 */
class TenderCocFilters {
	companion object{
		val districtMap = mapOf(
			"en" to listOf("Chamarajanagar", "Mandya"),
			"hi" to listOf("चामराजनगर", "मांड्या"),
			"kn" to listOf("ಚಾಮರಾಜನಗರ", "ಮಂಡ್ಯ"),
			"ta" to listOf("சாமராஜநகர்", "மாண்டியா"),
			"te" to listOf("చామరాజనగర్", "మాండ్యా")
		)

		val talukMap = mapOf(
			"en" to listOf("Nanjangud", "Talvandi", "Holenarsipur", "Channarayapatna", "Channapatna"),
			"hi" to listOf("नंजनगुड", "तलवंडी", "होलेनारासिपुर", "चन्नारायपटना", "चन्नापटना"),
			"kn" to listOf("ನಂಜನಗೂಡು", "ತಾಳವಾಡಿ", "ಹೊಳೆನರಸೀಪುರ", "ಚನ್ನರಾಯಪಟ್ಟಣ", "ಚನ್ನಪಟ್ಟಣ"),
			"ta" to listOf("நஞ்சன்கூடு", "தாளவண்டி", "ஹோலனர்சீப்பூர்", "சன்னராயப்பட்டணா", "சன்னப்பட்டணா"),
			"te" to listOf("నంజనగూడ్", "తాళవాడి", "హోలెనరసీపూర్", "చన్నరాయపట్టణ", "చన్నపట్టణ")
		)

		val varietyMap = mapOf(
			"en" to listOf("Naati"),
			"hi" to listOf("नाटी"),
			"kn" to listOf("ನಾಟಿ"),
			"ta" to listOf("நாட்டி"),
			"te" to listOf("నాటి")
		)

	}
}