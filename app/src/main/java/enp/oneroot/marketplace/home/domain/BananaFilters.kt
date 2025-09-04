package enp.oneroot.marketplace.home.domain

/**
 * The `BananaFilters` class provides static maps for filtering dry coconut data based on different criteria
 * such as district, taluk, and variety, supporting multiple languages.
 *
 * It acts as a central repository for language-specific filter options, making it easy to access and use
 * these values across different parts of the application.
 *
 * Usage:
 * ```
 *  val englishDistricts = BananaFilters.districtMap["en"]
 *  val kannadaTaluks = BananaFilters.talukMap["kn"]
 *  val hindiVarieties = BananaFilters.varietyMap["hi"]
 * ```
 */
class BananaFilters {
	companion object{
		val districtMap = mapOf(
			"en" to listOf("Chamarajanagar", "Mandya"),
			"hi" to listOf("चामराजनगर", "मांड्या"),
			"kn" to listOf("ಚಾಮರಾಜನಗರ ", "ಮಂಡ್ಯ"),
			"ta" to listOf("சாமராஜநகர்", "மாண்டியா"),
			"te" to listOf("చామరాజనగర్", "మాండ్యా")
		)

		val talukMap = mapOf(
			"en" to listOf("Nanjangud", "Talvadi", "Bannur", "Channapatna"),
			"hi" to listOf("नंजनगुडी", "धालवंडी", "पन्नुरा", "चन्नपट्टी"),
			"kn" to listOf("ನಂಜನಗೂಡು", "ತಾಳವಾಡಿ", "ಬನ್ನೂರು", "ಚನ್ನಪಟ್ಟಣ"),
			"ta" to listOf("நஞ்சன்கூடு", "தலவண்டி", "பன்னூர்", "சன்னபட்னா"),
			"te" to listOf("నంజనగూడ్", "తలవాడి", "బన్నూర్", "చన్నపట్న")
		)

		val varietyMap = mapOf(
			"en" to listOf("G9", "Yelakki", "Nendra", "Red"),
			"hi" to listOf("जी9", "एळक्की", "नेन्द्र", "लाल"),
			"kn" to listOf("ಜಿ9", "ಏಲಕ್ಕಿ", "ನೆಂದ್ರ", "ಕೆಂಪು"),
			"ta" to listOf("ஜி9", "யேலக்கி", "நென்றா", "சிவப்பு"),
			"te" to listOf("జి9", "యెలక్కి", "నేంద్ర", "ఎరుపు")
		)
	}
}