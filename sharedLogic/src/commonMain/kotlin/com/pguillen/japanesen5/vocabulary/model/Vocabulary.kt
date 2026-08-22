package com.pguillen.japanesen5.vocabulary.model

data class Vocabulary(
	val id: String,
	val category: VocabularyCategory,
	val meanings: List<String>,
	val kana: String,
	val alternativeKana: List<String> = emptyList(),
	val kanji: String? = null,
	val context: String? = null
)

fun Vocabulary.isValidJapaneseAnswer(answer: String): Boolean {
	val normalized = answer.trim()

	return normalized == kana ||
			normalized == kanji ||
			normalized in alternativeKana
}

fun Vocabulary.isValidSpanishAnswer(answer: String): Boolean {
	val normalized = answer.trim().lowercase()

	return meanings.any {
		it.lowercase() == normalized
	}
}

