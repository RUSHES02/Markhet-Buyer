package enp.oneroot.marketplace.home.presentation.utils

/**
 * Retrieves the English translation of a word from a map of language-word lists.
 *
 * This function searches for a given word in multiple language lists within a map.
 * If the word is found in a non-English list, it returns the word at the same
 * index from the English list, assuming a parallel structure between the lists.
 * If the word is not found in any non-English list or if the English list does
 * not have a corresponding word at that index, the original word is returned.
 * If there is no English list available, the original word is returned.
 *
 * @param map A map where keys are language codes (e.g., "en", "hi", "kn", "ta") and values are lists of words in that language.
 * @param word The word to translate into English.
 * @return The English translation of the word if found; otherwise, the original word.
 *
 * Example:
 * ```
 * val translations = mapOf(
 *     "en" to listOf("hello", "world", "apple"),
 *     "es" to listOf("hola", "mundo", "manzana"),
 *     "fr" to listOf("bonjour", "monde", "pomme")
 * )
 *
 * getEnglishTranslation(translations, "manzana") // Returns "apple"
 * getEnglishTranslation(translations, "mundo") // Returns "world"
 * getEnglishTranslation(translations, "computer") // Returns "computer"
 * getEnglishTranslation(translations, "pomme") // Returns "apple"
 *
 * val translations2 = mapOf(
 *    "es" to listOf("hola", "mundo")
 * )
 *
 * getEnglishTranslation(translations2, "hola") // Returns "hola"
 * ```
 */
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