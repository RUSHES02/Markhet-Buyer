package com.example.markhetbuyerclient.home.domain

class TurmericFilters {
	companion object{
		val districtMap = mapOf(
			"en" to listOf("Chamrasnager"),
			"hi" to listOf("चामराजनगर"),
			"kn" to listOf("ಚಾಮರಾಜನಗರ"),
			"ta" to listOf("சாமராச்நகர்")
		)
		
		val talukMap = mapOf(
			"en" to listOf("Talvandi", "Gundlupete"),
			"hi" to listOf("तलवंडी", "गुंडलुपेट"),
			"kn" to listOf("ತಾಲ್ವಾಂಡಿ", "ಗುಂಡ್ಲುಪೇಟೆ"),
			"ta" to listOf("தால்வண்டி", "குண்ட்லுபேட்டே")
		)
		
		val varietyMap = mapOf(
			"en" to listOf("Erode", "Salem", "Pratibha", "Sangeli Selam"),
			"hi" to listOf("इरोड", "सलेम", "प्रतिबा", "सांगली सेलम"),
			"kn" to listOf("ಈರೋಡ್", "ಸೇಲಂ", "ಪ್ರತಿಭಾ", "ಸಾಂಗಲಿ ಸೇಲಂ"),
			"ta" to listOf("ஈரோடு", "சேலம்", "பிரதிபா", "சங்கலி சேலம்")
		)
		
		val polishTypeMap = mapOf(
			"en" to listOf("Unpolished", "Single Polished", "Doubled Polished", "Raw"),
			"hi" to listOf("अनपॉलिश्ड", "सिंगल पॉलिश्ड", "डबल पॉलिश्ड", "रॉ"),
			"kn" to listOf("ಪಾಲಿಶ್ ಮಾಡದ", "ಸಿಂಗಲ್ ಪೋಲೀಸ್ಡ್", "ಡಬಲ್ ಪ್ಲೇಟ್ ಪೋಲೀಸ್ಡ್", "ರಾ"),
			"ta" to listOf("பாலிஷ்", "சிங்கிள் பாலிஷ்", "டபுள் பாலிஷ்", "ரா")
		)
		
		val turmericTypeMap = mapOf(
			"en" to listOf("IPM", "Organic", "Regular"),
			"hi" to listOf("आईपीएम", "ऑर्गेनिक", "नियमित"),
			"kn" to listOf("ಈಗ", "ಸಾವಯವ", "ನಿಯಮಿತ"),
			"ta" to listOf("ஐபிஎம்", "ஆர்கானிக்", "ரெகுலர்")
		)
	}
}