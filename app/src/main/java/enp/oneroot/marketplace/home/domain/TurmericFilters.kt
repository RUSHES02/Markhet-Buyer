package enp.oneroot.marketplace.home.domain

/**
 * The `TurmericFilters` class provides static maps for filtering dry coconut data based on different criteria
 * such as district, taluk, and variety, supporting multiple languages.
 *
 * It acts as a central repository for language-specific filter options, making it easy to access and use
 * these values across different parts of the application.
 *
 * Usage:
 * ```
 *  val englishDistricts = TurmericFilters.districtMap["en"]
 *  val kannadaTaluks = TurmericFilters.talukMap["kn"]
 *  val hindiVarieties = TurmericFilters.varietyMap["hi"]
 * ```
 */
class TurmericFilters {
	companion object{
		val districtMap = mapOf(
			"en" to listOf("Chamarajanagar"),
			"hi" to listOf("चामराजनगर"),
			"kn" to listOf("ಚಾಮರಾಜನಗರ"),
			"ta" to listOf("சாமராஜநகர்"),
			"te" to listOf("చామరాజనగర్")
		)

		val talukMap = mapOf(
			"en" to listOf("Talvadi", "Gundlupete"),
			"hi" to listOf("तलवंडी", "गुंडलुपेट"),
			"kn" to listOf("ತಾಳವಾಡಿ", "ಗುಂಡ್ಲುಪೇಟೆ"),
			"ta" to listOf("தால்வாடி", "குண்ட்லுபேட்டே"),
			"te" to listOf("తల్వాడి", "గుండ్లుపేటె")
		)

		val varietyMap = mapOf(
			"en" to listOf("Erode", "Salem", "Chamarajanagar", "Sangli"),
			"hi" to listOf("इरोड", "सलेम", "चामराजनगर", "सांगली"),
			"kn" to listOf("ಈರೋಡ್", "ಸೇಲಂ", "ಚಾಮರಾಜನಗರ", "ಸಾಂಗ್ಲಿ"),
			"ta" to listOf("ஈரோடு", "சேலம்", "சாமராஜநகர்", "சாங்க்லி"),
			"te" to listOf("ఈరోడ్", "సేలం", "చామరాజనగర్", "సాంగ్లీ")
		)

		val polishTypeMap = mapOf(
			"en" to listOf("Unpolished", "Single Polished", "Doubled Polished", "Raw"),
			"hi" to listOf("अनपॉलिश्ड", "सिंगल पॉलिश्ड", "डबल पॉलिश्ड", "रॉ"),
			"kn" to listOf("ಅನ್ಪಾಲಿಷ್ಡ್", "ಸಿಂಗಲ್ ಪಾಲಿಷ್ಡ್", "ಡಬಲ್ ಪಾಲಿಷ್ಡ್", "ಬೇಯಿಸದೆ ಇರುವ"),
			"ta" to listOf("பாலிஷ் செய்யாதது", "ஒற்றை பாலிஷ்", "இரட்டை பாலிஷ்", "மூலப்பொருள்"),
			"te" to listOf("పాలిష్ చేయనిది", "సింగిల్ పాలిష్", "డబుల్ పాలిష్", "రా")
		)

		val turmericTypeMap = mapOf(
			"en" to listOf("IPM", "Organic", "Regular"),
			"hi" to listOf("आईपीएम", "ऑर्गेनिक", "नियमित"),
			"kn" to listOf("ಐಪಿಎಂ", "ಸಾವಯವ", "ನಿಯಮಿತ"),
			"ta" to listOf("ஐபிஎம்", "ஆர்கானிக்", "வழக்கமான"),
			"te" to listOf("ఐపిఎం", "సేంద్రీయ", "సాధారణ")
		)
	}
}