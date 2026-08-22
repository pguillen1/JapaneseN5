package com.pguillen.japanesen5.vocabulary.data

import com.pguillen.japanesen5.vocabulary.model.Vocabulary
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

val countriesAndLanguagesVocabulary = listOf(
	Vocabulary(
		id = "country",
		category = VocabularyCategory.COUNTRIES_AND_LANGUAGES,
		meanings = listOf("país"),
		kana = "くに",
		kanji = "国",
	),
	Vocabulary(
		id = "japan",
		category = VocabularyCategory.COUNTRIES_AND_LANGUAGES,
		meanings = listOf("Japón"),
		kana = "にほん",
		kanji = "日本",
	),
	Vocabulary(
		id = "japanese_language",
		category = VocabularyCategory.COUNTRIES_AND_LANGUAGES,
		meanings = listOf("japonés", "idioma japonés"),
		kana = "にほんご",
		kanji = "日本語",
	),
	Vocabulary(
		id = "japanese_person",
		category = VocabularyCategory.COUNTRIES_AND_LANGUAGES,
		meanings = listOf("japonés", "japonesa"),
		kana = "にほんじん",
		kanji = "日本人",
		context = "Se refiere a una persona de Japón, no al idioma.",
	),
	Vocabulary(
		id = "america",
		category = VocabularyCategory.COUNTRIES_AND_LANGUAGES,
		meanings = listOf("Estados Unidos"),
		kana = "アメリカ",
		kanji = null,
	),
	Vocabulary(
		id = "american_person",
		category = VocabularyCategory.COUNTRIES_AND_LANGUAGES,
		meanings = listOf("estadounidense", "americano"),
		kana = "アメリカじん",
		kanji = "アメリカ人",
	),
	Vocabulary(
		id = "england",
		category = VocabularyCategory.COUNTRIES_AND_LANGUAGES,
		meanings = listOf("Reino Unido", "Inglaterra"),
		kana = "イギリス",
		kanji = null,
	),
	Vocabulary(
		id = "english_language",
		category = VocabularyCategory.COUNTRIES_AND_LANGUAGES,
		meanings = listOf("inglés", "idioma inglés"),
		kana = "えいご",
		kanji = "英語",
	),
	Vocabulary(
		id = "china",
		category = VocabularyCategory.COUNTRIES_AND_LANGUAGES,
		meanings = listOf("China"),
		kana = "ちゅうごく",
		kanji = "中国",
	),
	Vocabulary(
		id = "chinese_language",
		category = VocabularyCategory.COUNTRIES_AND_LANGUAGES,
		meanings = listOf("chino", "idioma chino"),
		kana = "ちゅうごくご",
		kanji = "中国語",
	),
	Vocabulary(
		id = "foreign_country",
		category = VocabularyCategory.COUNTRIES_AND_LANGUAGES,
		meanings = listOf("país extranjero", "extranjero"),
		kana = "がいこく",
		kanji = "外国",
		context = "Aquí 'extranjero' se refiere a otro país, no a una persona.",
	),
	Vocabulary(
		id = "foreign_language",
		category = VocabularyCategory.COUNTRIES_AND_LANGUAGES,
		meanings = listOf("idioma extranjero"),
		kana = "がいこくご",
		kanji = "外国語",
	),
)