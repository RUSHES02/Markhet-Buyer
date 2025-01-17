package com.example.markhetbuyerclient.home.presentation.utils

fun getEnglishTranslation(map: Map<String, List<String>>, word: String): String {
	val englishList = map["en"] ?: return word // Get the English list
	map.forEach { (lang, list) ->
		if (lang != "en" && list.contains(word)) {
			val index = list.indexOf(word)
			return englishList.getOrNull(index)!! // Return the corresponding English word
		}
	}
	return word // Return null if the word is not found in any list
}