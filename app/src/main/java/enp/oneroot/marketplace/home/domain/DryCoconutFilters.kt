package enp.oneroot.marketplace.home.domain

/**
 * The `DryCoconutFilters` class provides static maps for filtering dry coconut data based on different criteria
 * such as district, taluk, and variety, supporting multiple languages.
 *
 * It acts as a central repository for language-specific filter options, making it easy to access and use
 * these values across different parts of the application.
 *
 * Usage:
 * ```
 *  val englishDistricts = DryCoconutFilters.districtMap["en"]
 *  val kannadaTaluks = DryCoconutFilters.talukMap["kn"]
 *  val hindiVarieties = DryCoconutFilters.varietyMap["hi"]
 * ```
 */
class DryCoconutFilters {
	companion object{
		val districtMap = mapOf(
			"en" to listOf("Chamarajanagar", "Mandya", "Hassan", "Tumkur", "Ramnagar"),
			"hi" to listOf("समराजनगर", "मंडिया", "हासन", "तुमकुर", "रामनगर"),
			"kn" to listOf("ಚಾಮರಾಜನಗರ", "ಮಂಡ್ಯ", "ಹಾಸನ", "ತುಮಕೂರು", "ರಾಮನಗರ"),
			"ta" to listOf("சாமராஜநகர்", "மாண்டியா", "ஹாசன்", "தும்கூர்", "ராம்நகர்"),
			"te" to listOf("చామరాజನಗರ", "మాండ్య", "హాసన్", "తుమకూరు", "రామనగర్")
		)

		val talukMap = mapOf(
			"en" to listOf("Talvandi"),
			"hi" to listOf("तलवंडी"),
			"kn" to listOf("ತಾಳವಾಡಿ"),
			"ta" to listOf("தல்வாண்டி"),
			"te" to listOf("తల్వాండి")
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